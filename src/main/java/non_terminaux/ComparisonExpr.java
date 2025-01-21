package non_terminaux;

import compiler.SyntaxException;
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

    public static ComparisonExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExpr comparisonExpr = new ComparisonExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière
        // on lit un addExpr
        if (!tokens.isEmpty()) {
            try {
                comparisonExpr.setAddExpr(AddExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un addExpr dans un comparisonExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un comparisonExpr impossible : addExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un comparisonExprBis
        if (!tokens.isEmpty()) {
            try {
                comparisonExpr.setComparisonExprBis(ComparisonExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une comparisonExprBis dans un comparisonExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un comparisonExpr impossible : comparisonExprBis nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        return comparisonExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if(!comparisonExprBis.isItEmpty()) {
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
