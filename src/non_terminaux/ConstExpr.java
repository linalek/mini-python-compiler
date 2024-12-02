package non_terminaux;

public class ConstExpr {
    private Const constItem;
    private ExprBis exprBis;

    public ConstExpr() {
        this.constItem = null;
        this.exprBis = null;
    }

    public void setConstConst(Const constItem) {
        this.constItem = constItem;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public Const getConstConst() {
        return this.constItem;
    }
    public ExprBis getExprBis() {
        return exprBis;
    }
}
