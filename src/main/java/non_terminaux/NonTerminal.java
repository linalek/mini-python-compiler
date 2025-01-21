package non_terminaux;

import compiler.ErrorException;
import terminaux.Token;

import java.util.ArrayList;

public abstract class NonTerminal {
    private static ArrayList<ErrorException> errors;

    public abstract String toString(int indent);

    public static void addError(ErrorException error) {
        errors.add(error);
    }

    public static void initErrors() {
        errors = new ArrayList<>();
    }

    public static ArrayList<ErrorException> getErrors() {
        return errors;
    }

    public static void printErrors(ArrayList<ErrorException> errors) {
        for (ErrorException error : errors) {
            System.out.println(error.getMessage() + ", ligne " + error.getLine());
        }
        System.out.println("\n");
    }

    public static void cutTokensToLine(ArrayList<Token> tokens, int line) {
        for (int i = 0; i < tokens.size(); ) {
            if (tokens.get(i).getLine() <= line) {
                tokens.remove(i); // Supprime l'élément, pas besoin d'incrémenter `i`
            } else {
                break; // Sort de la boucle dès que la condition n'est plus respectée
            }
        }
    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getValue() + " (" + token.getCode() + "), ligne " + token.getLine());
        }
    }
}
