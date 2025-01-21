package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class AndExprBis extends NonTerminal implements CanBeEmpty {
    private NotExpr notExpr;
    private AndExprBis andExprBis;

    public AndExprBis() {
        this.notExpr = null;
        this.andExprBis = null;
    }

    public void setNotExpr(NotExpr notExpr) {
        this.notExpr = notExpr;
    }

    public void setAndExprBis(AndExprBis andExprBis) {
        this.andExprBis = andExprBis;
    }

    @Override
    public Boolean isItEmpty() {
        return notExpr == null && andExprBis == null;
    }

    public static AndExprBis read(ArrayList<Token> tokens) {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        AndExprBis andExprBis = new AndExprBis();

        int line = tokens.getFirst().getLine();

        // on vérifie le "and"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 30) {
            tokens.removeFirst();
        } else {
            return andExprBis;
        }

        //on continue car on sait que l'on est dans un and
        try{
            // on lit un notExpr
            int sizeErrors = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    andExprBis.setNotExpr(NotExpr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après un and", line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après un and", line);
            }

            // on lit un andExprBis que si le and n'a pas fait d'erreur
            if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
                andExprBis.setAndExprBis(AndExprBis.read(tokens));
            }
        } catch (ErrorException e) {
            addError(e);
            cutTokensToLine(tokens, line);
        }
        return andExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (!andExprBis.isItEmpty()) {
            res.append("\t".repeat(indentation));
            res.append("and\n");
            res.append(notExpr.toString(indentation + 1));
            res.append(andExprBis.toString(indentation + 1));
        }
        else {
            res.append(notExpr.toString(indentation ));
        }
        return res.toString();
    }
}
