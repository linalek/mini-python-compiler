package compiler;

import non_terminaux.File;
import non_terminaux.NonTerminal;
import terminaux.Token;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Compiler {
    public static List<ErrorException> compile(String code){
        Lexeur lexeur = new Lexeur(code);
        lexeur.analyze();
        if (!lexeur.getErrors().isEmpty()){
            NonTerminal.printErrors(lexeur.getErrors());
            return lexeur.getErrors();
        }
        // printTokens(lexeur.tokens);
        Parser parser = new Parser(lexeur.tokens);
        File file = parser.parse();

        if (!File.getErrors().isEmpty()){
            NonTerminal.printErrors(File.getErrors());
            return File.getErrors();
        }

        try (FileWriter writer = new FileWriter("src/main/ressources/tree/tree.txt")) {
            writer.write(file.toString(0));
            System.out.println("Le fichier a été écrit avec succès.");
        } catch (IOException e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }

        try {
            // Commande pour exécuter le script Python
            ProcessBuilder pb = new ProcessBuilder("python3", "src/main/ressources/tree/drawTree.py", "src/main/ressources/tree/tree.txt");

            // Lancer le processus
            Process process = pb.start();

            // Lire la sortie du script Python
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            // Lire les erreurs (si nécessaire)
            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            while ((line = errorReader.readLine()) != null) {
                System.err.println(line);
            }

            // Attendre la fin du processus
            int exitCode = process.waitFor();
            System.out.println("Script terminé avec le code de sortie : " + exitCode + "\n");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return new ArrayList<>();
    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getValue() + " (" + token.getCode() + "), ligne " + token.getLine());
        }
    }
}
