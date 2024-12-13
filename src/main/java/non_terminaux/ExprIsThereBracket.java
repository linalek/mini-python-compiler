package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ExprIsThereBracket extends NonTerminal {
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
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprIsThereBracket exprIsThereBracket = new ExprIsThereBracket();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                exprIsThereBracket.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans un exprIsThereBracket impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un exprIsThereBracket impossible : Expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un isThereBracket
        try {
            exprIsThereBracket.setIsThereBracket(IsThereBracket.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un isThereBracket dans un exprIsThereBracket impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }

        return exprIsThereBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("exprIsThereBracket");
        res.append(this.expr.toString(indentation+1));
        res.append(this.isThereBracket.toString(indentation+1));
        return  res.toString();
    }
}
