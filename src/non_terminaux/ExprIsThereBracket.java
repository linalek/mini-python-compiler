package non_terminaux;

public class ExprIsThereBracket {
    private Expr expr;
    private IsThereBracket isThereBracket;

    public ExprIsThereBracket() {
        this.expr = null;
        this.isThereBracket = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setIsThereBracket(IsThereBracket isThereBracket){
        this.isThereBracket = isThereBracket;
    }

    public Expr getExpr(){
        return this.expr;
    }
    public IsThereBracket getIsThereBracket(){
        return this.isThereBracket;
    }
}
