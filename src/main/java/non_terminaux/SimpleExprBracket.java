package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprBracket extends NonTerminal {

    private Expr expr;
    private ExprBis exprBis;

    public SimpleExprBracket() {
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
        return expr;
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static SimpleExprBracket read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        SimpleExprBracket simpleExprBracket = new SimpleExprBracket();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le [
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : [ nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                simpleExprBracket.setExpr(Expr.read(tokens));
            } catch (Exception e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans un simpleExprBracket impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : expr nécessaire après un [, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le ]
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : ] nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 50) {
            tokens = copyTokens;
            throw new SyntaxException("Pas un SimpleExprBracket");
        }

        //on lit un exprBis
       try {
            simpleExprBracket.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une exprBis dans un simpleExprBracket impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
        }


        return simpleExprBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("simpleExprBracket\n");
        res.append(expr.toString(indentation+1));
        res.append(exprBis.toString(indentation+1));
        return  res.toString();
    }
}
