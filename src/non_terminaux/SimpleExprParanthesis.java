package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprParanthesis {
    private Expr expr;
    private ExprBis exprBis;

    public SimpleExprParanthesis() {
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
        return this.expr;
    }
    public ExprBis getExprBis() {
        return this.exprBis;
    }

    public static SimpleExprParanthesis read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
