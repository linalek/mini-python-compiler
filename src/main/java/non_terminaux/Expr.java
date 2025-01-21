package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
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

    public static Expr read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Expr expr = new Expr();

        //on lit un orExpr
        if (!tokens.isEmpty()) {
            try {
                expr.setOrExpr(OrExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de Expr");
            }
        } else {
            throw new NotThisRule("Pas de Expr");
        }

        return expr;
    }

        public String toString ( int indentation){
            return orExpr.toString(indentation);
        }
    }

