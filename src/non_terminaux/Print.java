package non_terminaux;

public class Print {
    private Expr expr;

    public Print(){
        expr = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }
    public Expr getExpr(){
        return expr;
    }
}
