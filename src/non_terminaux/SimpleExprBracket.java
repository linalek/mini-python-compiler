package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprBracket {
    private Expr expr;
    private ExprBis exprBis;

    public SimpleExprBracket() {
        this.expr = null;
        this.exprBis = null;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public Expr getExpr() {
        return expr;
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static SimpleExprBracket read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
