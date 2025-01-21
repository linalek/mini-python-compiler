package non_terminaux;

import compiler.SyntaxException;
import terminaux.Binop;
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

    public static ExprListBis read(ArrayList<Token> tokens) throws SyntaxException {
        ExprListBis exprListBis = new ExprListBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on vérifie la ,
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 48) {
            tokens.removeFirst();
        } else {
            return new ExprListBis();
        }
        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                exprListBis.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un expr dans un exprListBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un exprListBis impossible : expr nécessaire après une virgule, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un exprListBis
        if (!tokens.isEmpty()) {
            try {
                exprListBis.setExprListBis(ExprListBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un exprListBis dans un exprListBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un exprListBis impossible : exprListBis nécessaire après une expr, à la ligne : "+ tokens.getFirst().getLine());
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
