package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ExprBracket extends NonTerminal{
    private ArrayList<Expr> expr;
    private ExprBis exprBis;

    public ExprBracket() {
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

    public static ExprBracket read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprBracket exprBracket = new ExprBracket();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le token [
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprBracket impossible : ( nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit une liste d'expr
        //on teste s'il y a une ]
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47){
            tokens.removeFirst();
        }
        else {
            //on vérifie le premier Expr
            if (!tokens.isEmpty()) {
                try {
                    exprBracket.addExpr(Expr.read(tokens));
                } catch (SyntaxException e) {
                    tokens = copyTokens;
                    throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
                }
            } else {
                tokens = copyTokens;
                throw new SyntaxException("Erreur dans les crochets, il faut un expr, à la ligne : "+ tokens.getFirst().getLine());
            }
            //implémentation de l'étoile dans la règle pour les paramètres
            while (!tokens.isEmpty()) {
                //on vérifie la ,
                if (tokens.getFirst().getCode() == 48 && !exprBracket.expr.isEmpty()) {
                    tokens.removeFirst();
                } else {
                    break;
                }
                //on vérifie s'il y a un expr
                if (!tokens.isEmpty()) {
                    try {
                        exprBracket.addExpr(Expr.read(tokens));
                    } catch (SyntaxException e) {
                        tokens = copyTokens;
                        throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
                    }
                } else {
                    tokens = copyTokens; //on revient à comme avant
                    throw new SyntaxException("Lecture d'un ExprBracket impossible : erreur dans les expr entre crochets, à la ligne : "+ tokens.getFirst().getLine());
                }
            }
        }
        //on vérifie le token ]
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprBracket impossible : ] nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un exprBis
        try{
            exprBracket.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une exprBis dans un exprBracket impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }
        //exprBis peut etre le mot vide

        return exprBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("List");
        res.append("\n");
        res.append("\t".repeat(indentation+1));
        res.append("\n");
        //res.append("ExprBracket\n");
        for (Expr expression : expr) {
            res.append(expression.toString(indentation+2));
        }
        res.append(this.exprBis.toString(indentation+1));
        return  res.toString();
    }
}

