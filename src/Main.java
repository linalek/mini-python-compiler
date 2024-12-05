import java.util.ArrayList;

import non_terminaux.Affectation;
import non_terminaux.Suite;
import non_terminaux.SyntaxException;
import terminaux.Ident;
import terminaux.Character;
import terminaux.Token;

public class Main {
    public static void main(String[] args) throws SyntaxException {
        TestLexeur.testLexeurFiles();
        //Suite.read(null);
    }

    public static void printTokens(ArrayList<Token> tokens){
        for (Token token : tokens){
            System.out.println(token.getClass().getName() + " : " + token.getValue());
        }
    }
}

