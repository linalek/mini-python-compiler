package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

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

    public static ExprIsThereBracket read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
