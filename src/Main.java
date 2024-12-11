import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import non_terminaux.File;
import non_terminaux.Suite;
import non_terminaux.SyntaxException;
import terminaux.Ident;
import terminaux.Character;
import terminaux.Token;

public class Main {
    public static void main(String[] args) throws SyntaxException, LexicalException {
        //TestLexeur.testLexeurFiles();

        Lexeur lexeur = new Lexeur(readFile("src/test/test3.txt"));
        lexeur.analyze();
        Parser parser = new Parser(lexeur.tokens);
        printTokens(lexeur.tokens);
        File file = null;

        try{
            file = parser.parse();
        } catch (SyntaxException e){
            System.out.println("!!! SyntaxException was thrown: " + e.getMessage());
            printTokens(lexeur.tokens);
        } catch (Exception e){
            System.out.println("!!! Une erreur est survenue : " + e.getMessage() + "\nToken restants :");
            printTokens(lexeur.tokens);

        }
        try (FileWriter writer = new FileWriter("src/arbre.txt")) {
            writer.write(file.toString(0));
            System.out.println("!!! Le fichier a été écrit avec succès.");
            printTokens(lexeur.tokens);
        } catch (IOException e) {
            System.out.println("!!! Une erreur est survenue : " + e.getMessage());
        }

        try {
            // Commande pour exécuter le script Python
            ProcessBuilder pb = new ProcessBuilder("python3", "src/drawTree.py", "src/arbre.txt");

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
            System.out.println("Script terminé avec le code de sortie : " + exitCode);
        } catch (Exception e) {
            e.printStackTrace();
        }



    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getClass().getName() + " : " + token.getValue() + " (" + token.getCode() + ")");
        }
    }

    private static String readFile(String name) {
        try {
            return new String(Files.readAllBytes(Paths.get(name)));
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            return null;
        }
    }
}

