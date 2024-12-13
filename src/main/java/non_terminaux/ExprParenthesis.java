package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ExprParenthesis extends NonTerminal{
    private ArrayList<Expr> expr;
    private ExprBis exprBis;

    public ExprParenthesis() {
        this.expr = new ArrayList<>();
        this.exprBis = null;
    }

    public void addExpr(Expr expr) {
        this.expr.add(expr);
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public ArrayList<Expr> getExpr() {
        return expr;
    }
    public Expr getExpr(int i) {
        return expr.get(i);
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static ExprParenthesis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprParenthesis exprParenthesis = new ExprParenthesis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le token (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprBracket impossible : ( nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit une liste d'expr
        //on teste s'il y a une )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45){
            tokens.removeFirst();
        }
        else {
            //on vérifie le premier Ident
            if (!tokens.isEmpty()) {
                try {
                    exprParenthesis.addExpr(Expr.read(tokens));
                } catch (SyntaxException e) {
                    tokens = copyTokens;
                    throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
                }
            } else {
                tokens = copyTokens;
                throw new SyntaxException("Erreur dans les parathèses, il faut un expr, à la ligne : "+ tokens.getFirst().getLine());
            }
            //implémentation de l'étoile dans la règle pour les paramètres
            while (!tokens.isEmpty()) {
                //on vérifie la ,
                if (tokens.getFirst().getCode() == 48 && !exprParenthesis.expr.isEmpty()) {
                    tokens.removeFirst();
                } else {
                    break;
                }
                //on vérifie s'il y a un expr
                if (!tokens.isEmpty()) {
                    try {
                        exprParenthesis.addExpr(Expr.read(tokens));
                    } catch (SyntaxException e) {
                        tokens = copyTokens;
                        throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
                    }
                } else {
                    tokens = copyTokens; //on revient à comme avant
                    throw new SyntaxException("Lecture d'un ExprParenthesis impossible : erreur dans les expr entre paranthèses, à la ligne : "+ tokens.getFirst().getLine());
                }
            }
        }
        //on vérifie le token )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprParenthesis impossible : ) nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un exprBis
        try{
            exprParenthesis.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une exprBis dans un exprParenthesis impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }
        //exprBis peut etre le mot vide

        return exprParenthesis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("exprParenthesis\n");
        res.append("\t".repeat(indentation+1));
        res.append("parenthesis\n");
        for (Expr oneExpr : expr) {
            res.append(oneExpr.toString(indentation + 2));
        }
        res.append(exprBis.toString(indentation+1));
        return  res.toString();
    }
}

