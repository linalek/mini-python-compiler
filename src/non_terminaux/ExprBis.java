package non_terminaux;

public class ExprBis implements CanBeEmpty, AlternativeRule{
    private SimpleExprBracket simpleExprBracket;
    private BinopExpr binopExpr;

    public ExprBis() {
        this.simpleExprBracket = null;
        this.binopExpr = null;
    }

    public void setSimpleExprBracket(SimpleExprBracket simpleExprBracket) {
        this.simpleExprBracket = simpleExprBracket;
    }

    public void setBinopExpr(BinopExpr binopExpr) {
        this.binopExpr = binopExpr;
    }

    @Override
    public Object findNotNull() {
        if (simpleExprBracket != null){
            return simpleExprBracket;
        }
        if (binopExpr != null){
            return binopExpr;
        }
        return null;
    }

    @Override
    public Boolean isItEmpty() {
        return simpleExprBracket == null && binopExpr == null;
    }
}
