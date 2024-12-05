package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class Not {
    private Expr expr;
    private ExprBis exprBis;

    public Not() {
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

    public static Not read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
