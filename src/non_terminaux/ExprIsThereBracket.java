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
        ExprIsThereBracket exprIsThereBracket = new ExprIsThereBracket();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                exprIsThereBracket.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans un exprIsThereBracket impossible :" + e.getMessage());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un exprIsThereBracket impossible : Expr nécessaire");
        }
        //on lit un isThereBracket
        if (!tokens.isEmpty()) {
            try {
                exprIsThereBracket.setIsThereBracket(IsThereBracket.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un isThereBracket dans un exprIsThereBracket impossible :" + e.getMessage());
            }
        } else {
            exprIsThereBracket.setIsThereBracket(new IsThereBracket()); // car exprIsThereBracket peut etre le mot vide
        }
        return exprIsThereBracket;
    }
}
