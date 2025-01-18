package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Expr extends NonTerminal {
    private OrExpr orExpr;

    public Expr() {
        this.orExpr = null;
    }

    public void setOrExpr(OrExpr orExpr) {
        this.orExpr = orExpr;
    }

    public static Expr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Expr expr = new Expr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on lit un orExpr
        if (!tokens.isEmpty()) {
            try {
                expr.setOrExpr(OrExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un OrExpr dans un expr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un expr impossible : orExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }
        return expr;
    }

    public String toString(int indentation) {
        return  orExpr.toString(indentation);
    }
}
