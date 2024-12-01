package non_terminaux;

import java.util.ArrayList;

public class ExprParanthesis {
    private ArrayList<Expr> expr;
    private ExprBis exprBis;

    public ExprParanthesis() {
        this.expr = new ArrayList<>();
        this.exprBis = null;
    }

    public void addExpr(Expr expr) {
        this.expr.add(expr);
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }
}

