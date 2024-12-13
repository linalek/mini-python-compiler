package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class IsThereElse extends NonTerminal implements CanBeEmpty{
    private Suite suite;

    public IsThereElse(){
        this.suite = null;
    }

    public void setSuite(Suite suite) {
        this.suite = suite;
    }

    @Override
    public Boolean isItEmpty() {
        return suite == null;
    }

    public Suite getSuite() {
        return suite;
    }

    public static IsThereElse read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        IsThereElse isThereElse = new IsThereElse();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on teste si on est vide ou si y'a pas de else -> on renvoie un vide
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 25){
            tokens.removeFirst();
            System.out.println("else");
        } else {
            return new IsThereElse();
        }

        //on vérifie s'il y les deux points
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
            tokens.removeFirst();
        }
        else {
            tokens = copyTokens;
            throw new SyntaxException("deux points manquants après un else, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie la suite
        try {
            isThereElse.setSuite(Suite.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une suite dans un else impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }
        return isThereElse;
    }
    public String toString(int indentation) {

        StringBuilder res = new StringBuilder();
        if (!isItEmpty()){
        res.append("\t".repeat(indentation));
        res.append("else\n");
        res.append(suite.toString(indentation+1));
        }
        return  res.toString();

    }
}
