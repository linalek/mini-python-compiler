package non_terminaux;

import compiler.NotThisRule;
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

    public static ExprList read(ArrayList<Token> tokens) throws NotThisRule {
        ExprList exprList = new ExprList();

        int sizeErrors = getErrors().size();

        //on lit un Expr
        try {
            exprList.setExpr(Expr.read(tokens));
        } catch (NotThisRule e) {
            throw new NotThisRule("Pas de ExprList");
        }

        //on lit un ExprListBis si pas d'erreur avant
        if (!tokens.isEmpty() && sizeErrors == getErrors().size()) {
            exprList.setExprListBis(ExprListBis.read(tokens));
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
