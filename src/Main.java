import java.util.ArrayList;

import terminaux.Token;

public class Main {
    public static void main(String[] args) {
        TestLexeur.testLexeurFiles();
    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getClass().getName() + " : " + token.getValue());
        }
    }
}

