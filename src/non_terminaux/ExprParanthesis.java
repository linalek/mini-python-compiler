package non_terminaux;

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
        while (!tokens.isEmpty()) {
            try {
                exprParanthesis.addExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                break;
            }
        }
        //on vérifie le token )
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un exprBracket impossible : ) nécessaire");
        }
        //on lit un exprBis
        exprParanthesis.setExprBis(ExprBis.read(tokens));
        //exprBis peut etre le mot vide

        return exprParanthesis;
        }
    }
}

