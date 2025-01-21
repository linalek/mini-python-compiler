package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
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

    public static IsThereElse read(ArrayList<Token> tokens) {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int line = tokens.getFirst().getLine();

        IsThereElse isThereElse = new IsThereElse();

        //on teste si on est vide ou si y'a pas de else -> on renvoie un vide
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 25){
            tokens.removeFirst();
            System.out.println("else");
        } else {
            return isThereElse;
        }

        //on continue, on sait qu'on est dans un else

        //on vérifie s'il y les deux points
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
            tokens.removeFirst();
        }
        else {
            addError(new ErrorException("Deux points manquants après un else", line));
            cutTokensToLine(tokens, line);
        }

        //on vérifie la suite
        try {
            isThereElse.setSuite(Suite.read(tokens));
        } catch (NotThisRule e) {
            addError(new ErrorException("Instructions vides ou incorrectes après un else", line));
            //ici ???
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
