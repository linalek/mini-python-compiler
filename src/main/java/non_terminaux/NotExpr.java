package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.beans.Expression;
import java.util.ArrayList;

public class NotExpr extends NonTerminal implements AlternativeRule {
    private NotNotExpr notNotExpr;
    private ComparisonExpr comparisonExpr;

    public NotExpr() {
        this.notNotExpr = null;
        this.comparisonExpr = null;
    }

    public void setNotNotExpr(NotNotExpr notNotExpr) {
        this.notNotExpr = notNotExpr;
    }

    public void setComparisonExpr(ComparisonExpr comparisonExpr) {
        this.comparisonExpr = comparisonExpr;
    }

    @Override
    public NonTerminal findNotNull() {
        if (notNotExpr != null) {
            return notNotExpr;
        }
        if (comparisonExpr != null) {
            return comparisonExpr;
        }
        return null;
    }

    public static NotExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        NotExpr notExpr = new NotExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière
        try {
            notExpr.setNotNotExpr(NotNotExpr.read(tokens));
        } catch (SyntaxException e) {
            try {
                notExpr.setComparisonExpr(ComparisonExpr.read(tokens));
            } catch (SyntaxException e1) {
                throw new SyntaxException("Lecture d'un notExpr impossible, à la ligne : " + tokens.getFirst().getLine());
            }
        }
        return notExpr;
    }

    public String toString(int indentation) {
        return findNotNull().toString(indentation);
    }
}
