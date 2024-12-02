package non_terminaux;

public class Return {
    private Expr expr;

    public Return(){
        this.expr = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public Expr getExpr(){
        return this.expr;
    }
}
