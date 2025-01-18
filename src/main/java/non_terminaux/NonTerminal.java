package non_terminaux;

import compiler.SyntaxException;
import terminaux.Integ;
import terminaux.Token;

import java.util.ArrayList;

public abstract class NonTerminal {
    private static ArrayList<SyntaxException> errors;

    public abstract String toString(int indent);

    public static void initErrors(){
        errors = new ArrayList<>();
    }

    public static void addError(SyntaxException error) {
        errors.add(error);
    }

    public static ArrayList<SyntaxException> getErrors() {
        return errors;
    }

    public static void printErrors(){
        for (SyntaxException error : errors) {
            System.out.println(error.getMessage() + ", ligne " + error.getLine());
        }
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


    public static void cutTokensToToken(ArrayList<Token> tokens, int code) {
        for (Token token : tokens) {
            if (token.getCode() != code) {
                tokens.removeFirst();
            } else {
                tokens.removeFirst();
                break;
            }
        }
    }
}
