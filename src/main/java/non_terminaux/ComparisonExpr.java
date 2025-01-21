package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class ComparisonExpr extends NonTerminal {
    private AddExpr addExpr;
    private ComparisonExprBis comparisonExprBis;

    public ComparisonExpr() {
        this.addExpr = null;
        this.comparisonExprBis = null;
    }

    public void setAddExpr(AddExpr addExpr) {
        this.addExpr = addExpr;
    }

    public void setComparisonExprBis(ComparisonExprBis comparisonExprBis) {
        this.comparisonExprBis = comparisonExprBis;
    }

    public static ComparisonExpr read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExpr comparisonExpr = new ComparisonExpr();

        int sizeErrors = getErrors().size();

        // on lit un addExpr
        if (!tokens.isEmpty()) {
            try {
                comparisonExpr.setAddExpr(AddExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de ComparisonExpr");
            }
        } else {
            throw new NotThisRule("Pas de ComparisonExpr");
        }

        // on lit un comparisonExprBis que si la lecture du addExpr c'est bien passée
        if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
            comparisonExpr.setComparisonExprBis(ComparisonExprBis.read(tokens));
        }

        return comparisonExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if(!comparisonExprBis.isItEmpty()) {
            res.append("\t".repeat(indentation));
            res.append(comparisonExprBis.getBinop().getValue() + "\n");
            res.append(addExpr.toString(indentation + 1));
            res.append(comparisonExprBis.toString(indentation + 1));
        }
        else{
            res.append(addExpr.toString(indentation));
        }
        return res.toString();
    }
}
