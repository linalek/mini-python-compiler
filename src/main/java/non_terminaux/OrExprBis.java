package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class OrExprBis extends NonTerminal implements CanBeEmpty {
    private AndExpr andExpr;
    private OrExprBis orExprBis;

    public OrExprBis() {
        this.andExpr = null;
        this.orExprBis = null;
    }

    public void setAndExpr(AndExpr andExpr) {
        this.andExpr = andExpr;
    }

    public void setOrExprBis(OrExprBis orExprBis) {
        this.orExprBis = orExprBis;
    }

    @Override
    public Boolean isItEmpty() {
        return andExpr == null && orExprBis == null;
    }


    public static OrExprBis read(ArrayList<Token> tokens) {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        OrExprBis orExprBis = new OrExprBis();

        int line = tokens.getFirst().getLine();

        // on vérifie le "or"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 31) {
            tokens.removeFirst();
        } else {
            return orExprBis; //c'est le mot vide
        }

        //on continue car on sait que l'on est dans un or
        try{
            // on lit un andExpr
            int sizeErrors = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    orExprBis.setAndExpr(AndExpr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après un or", line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après un or", line);
            }

            // on lit un orExprBis que si le and n'a pas fait d'erreur
            if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
                orExprBis.setOrExprBis(OrExprBis.read(tokens));
            }

        } catch (ErrorException e) {
            addError(e);
            cutTokensToLine(tokens, line);
        }

        return orExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (orExprBis.isItEmpty()) {
            res.append(andExpr.toString(indentation));
        }
        if (!orExprBis.isItEmpty()) {
            res.append("\t".repeat(indentation));
            res.append("or\n");
            res.append(andExpr.toString(indentation+1));
            res.append(orExprBis.toString(indentation+1));

        }
        return res.toString();
    }
}
