package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class IsThereBracket implements CanBeEmpty{

    private Expr expr1;
    private Expr expr2;

    public IsThereBracket(){
        this.expr1 = null;
        this.expr2 = null;
    }

    public void setExpr1(Expr expr1) {
        this.expr1 = expr1;
    }

    public void setExpr2(Expr expr2) {
        this.expr2 = expr2;
    }

    @Override
    public Boolean isItEmpty() {
        return expr1 == null || expr2 == null;
    }

    public Expr getExpr1() {
        return expr1;
    }
    public Expr getExpr2() {
        return expr2;
    }

    public static IsThereBracket read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
