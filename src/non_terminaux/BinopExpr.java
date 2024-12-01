package non_terminaux;

import terminaux.Binop;

public class BinopExpr {
    private Binop binop;
    private Expr expr;
    private ExprBis exprBis;

    public BinopExpr() {
        this.binop = null;
        this.expr = null;
        this.exprBis = null;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }
}
