package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Expr extends NonTerminal implements AlternativeRule {
    private OrExpr orExpr;

    public Expr() {
        this.orExpr = null;
    }

    public void setOrExpr(OrExpr orExpr) {
        this.orExpr = orExpr;
    }

    @Override
    public NonTerminal findNotNull() {
        if (orExpr != null) {
            return orExpr;
        }
        return null;
    }

    public static Expr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Expr expr = new Expr();
        try{
            expr.setOrExpr(OrExpr.read(tokens));
            System.out.println("OrExpr ok");
        } catch (SyntaxException e) {
            throw new SyntaxException("Lecture d'une expr impossible, à la ligne : "+ tokens.getFirst().getLine());
        }
        return expr;
    }

    public String toString(int indentation) {
        return  findNotNull().toString(indentation);
    }
}
