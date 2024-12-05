package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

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

    public static Return read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
