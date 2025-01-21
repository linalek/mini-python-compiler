package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class OrExpr extends NonTerminal {
    private AndExpr andExpr;
    private OrExprBis orExprBis;

    public OrExpr() {
        this.andExpr = null;
        this.orExprBis = null;
    }

    public void setAndExpr(AndExpr andExpr) {
        this.andExpr = andExpr;
    }

    public void setOrExprBis(OrExprBis orExprBis) {
        this.orExprBis = orExprBis;
    }


    public static OrExpr read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        OrExpr orExpr = new OrExpr();

        int sizeErrors = getErrors().size();

        //on lit un andExpr
        if (!tokens.isEmpty()) {
            try {
                orExpr.setAndExpr(AndExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de OrExpr");
            }
        } else {
            throw new NotThisRule("Pas de OrExpr");
        }


        if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
            //on lit un OrExprBis ou pas que si la lecture du expr c'est bien passée
            orExpr.setOrExprBis(OrExprBis.read(tokens));
        }

        return orExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();

        if (!orExprBis.isItEmpty()) {
            res.append("\t".repeat(indentation));
            res.append("or\n");
            res.append(andExpr.toString(indentation + 1));
            res.append(orExprBis.toString(indentation + 1));
        } else {
            res.append(andExpr.toString(indentation));
        }
        return res.toString();
    }
}
