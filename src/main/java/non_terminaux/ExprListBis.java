package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class ExprListBis extends NonTerminal implements CanBeEmpty {
    private Expr expr;
    private ExprListBis exprListBis;

    public ExprListBis() {
        this.expr = null;
        this.exprListBis = null;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Expr getExpr() {
        return expr;
    }

    public void setExprListBis(ExprListBis exprListBis) {
        this.exprListBis = exprListBis;
    }

    public ExprListBis getExprListBis() {
        return exprListBis;
    }

    @Override
    public Boolean isItEmpty(){
        return exprListBis == null && expr == null;
    }

    public static ExprListBis read(ArrayList<Token> tokens) {
        ExprListBis exprListBis = new ExprListBis();

        int line = tokens.getFirst().getLine();

        //on vérifie la ,
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 48) {
            tokens.removeFirst();
        } else {
            return new ExprListBis();
        }

        try{
            //on lit un expr
            int sizeError = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    exprListBis.setExpr(Expr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après la virgule" , line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après la virgule" , line);
            }

            //on lit un exprListBis
            if (!tokens.isEmpty() & sizeError == getErrors().size()) {
                exprListBis.setExprListBis(ExprListBis.read(tokens));
            }
        } catch (ErrorException error){
            addError(error);
            cutTokensToLine(tokens, line);
        }

        return exprListBis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(expr.toString(indentation));
        if (!exprListBis.isItEmpty()) {
            res.append(exprListBis.toString(indentation));
        }
        return  res.toString();
    }
}
