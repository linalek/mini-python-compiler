package non_terminaux;

import terminaux.Token;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class SimpleExprParanthesis {
    private Expr expr;
    private ExprBis exprBis;

    public SimpleExprParanthesis() {
        this.expr = null;
        this.exprBis = null;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public Expr getExpr() {
        return this.expr;
    }
    public ExprBis getExprBis() {
        return this.exprBis;
    }

    public static SimpleExprParanthesis read(ArrayList<Token> tokens) throws SyntaxException {
        SimpleExprParanthesis simpleExprParanthesis = new SimpleExprParanthesis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        // on vérifie s'il y a (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une simpleExprParanthesis impossible : ( nécessaire");
        }

         //on lit un expr
         if (!tokens.isEmpty()) {
            try {
                simpleExprParanthesis.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans une simpleExprParanthesis impossible :" + e.getMessage());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une simpleExprParanthesis impossible : expr nécessaire après un =");
        }

        // on vérifie s'il y a )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une simpleExprParanthesis impossible : ) nécessaire");
        }

        //on lit un exprBis
        if (!tokens.isEmpty()) {
            try {
                simpleExprParanthesis.setExprBis(ExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans une simpleExprParanthesis impossible :" + e.getMessage());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une simpleExprParanthesis impossible : exprBis nécessaire");
        }

        return simpleExprParanthesis;
    }
}
