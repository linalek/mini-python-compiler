package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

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

    public static Print read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
