import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    //fonction pour lire un fichier et retourner une chaine de caractère
    public static String readFile(String name){
        try {
            String contenu = new String(Files.readAllBytes(Paths.get(name)));
            return contenu;
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            return null;
        }

    } 

    //classe pour faire des tests pour l'instant
    public static void main(String[] args) {
        System.out.println(readFile("src/test/test1.txt"));
        Lexeur lexeur = new Lexeur(readFile("src/test/test1.txt"));
        try{
            lexeur.analyze();
            printTokens(lexeur.tokens);
        } catch (LexicalException e) {
            System.err.println("Erreur lexicale : " + e.getMessage());
        }
    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getClass().getName() + " : " + token.value);
        }
    }
}

