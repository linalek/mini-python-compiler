package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ExprList extends NonTerminal implements CanBeEmpty {
    private Expr expr;
    private ExprListBis exprListBis;

    public ExprList() {
        this.expr=null;
        this.exprListBis=null;
    }

    @Override
    public Boolean isItEmpty(){
        return expr==null && exprListBis==null;
    }

    public Expr getExpr() {
        return expr;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public ExprListBis getExprListBis() {
        return exprListBis;
    }

    public void setExprListBis(ExprListBis exprListBis) {
        this.exprListBis = exprListBis;
    }

    public static ExprList read(ArrayList<Token> tokens) throws SyntaxException {
        ExprList exprList = new ExprList();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on lit un Expr
            try {
                exprList.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                return exprList;
            }
        //on lit un ExprListBis
        if (!tokens.isEmpty()) {
            try {
                exprList.setExprListBis(ExprListBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un exprListBis dans un ExprList impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un ExprList impossible : exprListBis nécessaire après un expr, à la ligne : "+ tokens.getFirst().getLine());
        }
        return exprList;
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
