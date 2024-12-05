package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class If {
    private Expr expr;
    private Suite suite;
    private IsThereElse isThereElse;

    public If(){
        expr = null;
        suite = null;
        isThereElse = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setSuite(Suite suite){
        this.suite = suite;
    }

    public void setIsThereElse(IsThereElse isThereElse) {
        this.isThereElse = isThereElse;
    }
    public Expr getExpr(){
        return expr;
    }
    public Suite getSuite(){
        return suite;
    }
    public IsThereElse getIsThereElse(){
        return isThereElse;
    }

    public static If read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
