package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class AndExpr extends NonTerminal {
    private NotExpr notExpr;
    private AndExprBis andExprBis;

    public AndExpr() {
        this.notExpr = null;
        this.andExprBis = null;
    }

    public void setNotExpr(NotExpr notExpr) {
        this.notExpr = notExpr;
    }

    public void setAndExprBis(AndExprBis andExprBis) {
        this.andExprBis = andExprBis;
    }


    public static AndExpr read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        AndExpr andExpr = new AndExpr();

        int sizeErrors = getErrors().size();

        // on lit un notExpr
        if (!tokens.isEmpty()) {
            try {
                andExpr.setNotExpr(NotExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de AndExpr");
            }
        } else {
            throw new NotThisRule("Pas de AndExpr");
        }

        // on lit un andExprBis que si le notExpr n'a pas fait d'erreur
        if (getErrors().size() == sizeErrors) {
            //on lit un OrExprBis ou pas que si la lecture du expr c'est bien passé
            andExpr.setAndExprBis(AndExprBis.read(tokens));
        }

        return andExpr;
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
