package non_terminaux;

import terminaux.Ident;

public class For {
    private Ident ident;
    private Expr expr;
    private Suite suite;

    public For(){
        this.ident = null;
        this.expr = null;
        this.suite = null;
    }

    public void setIdent(Ident ident){
        this.ident = ident;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setSuite(Suite suite){
        this.suite = suite;
    }
    public Ident getIdent(){
        return this.ident;
    }
    public Expr getExpr(){
        return this.expr;
    }
    public Suite getSuite(){
        return this.suite;
    }
}
