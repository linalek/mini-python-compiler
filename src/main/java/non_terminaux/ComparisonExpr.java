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

    @Override
    public NonTerminal findNotNull() {
        if (addExpr != null) {
            return addExpr;
        }
        if (comparisonExprBis != null) {
            return comparisonExprBis;
        }
        return null;
    }

    public static ComparisonExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExpr comparisonExpr = new ComparisonExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on lit un AddExpr
        try {
            comparisonExpr.setAddExpr(AddExpr.read(tokens));
            System.out.println("AddExpr ok");
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un addExpr dans un ComparisonExpr impossible :" + e.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }

        // on lit un ComparisonExprBis
        try {
            comparisonExpr.setComparisonExprBis(ComparisonExprBis.read(tokens));
            System.out.println("ComparisonExprBis ok");
        } catch (SyntaxException e1) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un comparisonExprBis dans un ComparisonExpr impossible :" + e1.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }
        return comparisonExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("comparison_expr\n");
        res.append(this.findNotNull().toString(indentation+1));
        return res.toString();
    }
}
