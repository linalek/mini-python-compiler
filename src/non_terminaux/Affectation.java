package non_terminaux;

import terminaux.Ident;

public class Affectation {
    private Ident ident;
    private Expr expr;

    public Affectation(){
        this.ident = null;
        this.expr = null;
    }

    public void setIdent(Ident ident) {
        this.ident = ident;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public Ident getIdent(){
        return this.ident;
    }
    public Expr getExpr(){
        return this.expr;
    }
}
