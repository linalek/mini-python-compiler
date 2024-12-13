package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprParenthesis extends NonTerminal{
    private Expr expr;
    private ExprBis exprBis;

    public SimpleExprParenthesis() {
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

    public static SimpleExprParenthesis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        SimpleExprParenthesis simpleExprParenthesis = new SimpleExprParenthesis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        // on vérifie s'il y a (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une simpleExprParenthesis impossible : ( nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

         //on lit un expr
         if (!tokens.isEmpty()) {
            try {
                simpleExprParenthesis.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans une simpleExprParenthesis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une simpleExprParenthesis impossible : expr nécessaire après un =, à la ligne : "+ tokens.getFirst().getLine());
        }

        // on vérifie s'il y a )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une simpleExprParenthesis impossible : ) nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un exprBis
        try {
            simpleExprParenthesis.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une expr dans une simpleExprParenthesis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
        }

        return simpleExprParenthesis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("simpleExprParenthesis\n");
        res.append(expr.toString(indentation+1));
        res.append(exprBis.toString(indentation+1));
        return  res.toString();
    }
}


