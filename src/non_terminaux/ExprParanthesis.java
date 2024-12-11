package non_terminaux;

import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class ExprParanthesis {
    private ArrayList<Expr> expr;
    private ExprBis exprBis;

    public ExprParanthesis() {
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

    public static ExprParanthesis read(ArrayList<Token> tokens) throws SyntaxException {
        ExprParanthesis exprParanthesis = new ExprParanthesis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le token (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprBracket impossible : ( nécessaire");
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
                    exprParanthesis.addExpr(Expr.read(tokens));
                } catch (SyntaxException e) {
                    tokens = copyTokens;
                    throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage());
                }
            } else {
                tokens = copyTokens;
                throw new SyntaxException("Erreur dans les parathèses, il faut un expr");
            }
            //implémentation de l'étoile dans la règle pour les paramètres
            while (!tokens.isEmpty()) {
                //on vérifie la ,
                if (tokens.getFirst().getCode() == 48 && !exprParanthesis.expr.isEmpty()) {
                    tokens.removeFirst();
                } else {
                    break;
                }
                //on vérifie s'il y a un expr
                if (!tokens.isEmpty()) {
                    try {
                        exprParanthesis.addExpr(Expr.read(tokens));
                    } catch (SyntaxException e) {
                        tokens = copyTokens;
                        throw new SyntaxException("Lecture d'une expr dans un non terminal not impossible :" + e.getMessage());
                    }
                } else {
                    tokens = copyTokens; //on revient à comme avant
                    throw new SyntaxException("Lecture d'un ExprParanthesis impossible : erreur dans les expr entre paranthèses");
                }
            }
        }
        //on vérifie le token )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprParanthesis impossible : ) nécessaire");
        }
        //on lit un exprBis
        try{
            exprParanthesis.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une exprBis dans un exprParanthesis impossible :" + e.getMessage());
        }
        //exprBis peut etre le mot vide

        return exprParanthesis;
    }
}

