package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprParenthesis extends NonTerminal{
    private Expr expr;

    public SimpleExprParenthesis() {
        this.expr = null;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Expr getExpr() {
        return this.expr;
    }

    public static SimpleExprParenthesis read(ArrayList<Token> tokens) throws NotThisRule {
        SimpleExprParenthesis simpleExprParenthesis = new SimpleExprParenthesis();

        int line = tokens.getFirst().getLine();

        // on vérifie s'il y a (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de SimpleExprParenthesis");
        }

        try{
            //on lit un expr
            int sizeError = getErrors().size();

            if (!tokens.isEmpty()) {
                try {
                    simpleExprParenthesis.setExpr(Expr.read(tokens));
                } catch (NotThisRule e) {
                    if (tokens.getFirst().getCode() == 45){
                        throw new ErrorException("Paramètre manquant", line);
                    }
                    throw new ErrorException("Erreur dans l'expression après la parenthèse", line);
                }
            } else {
                throw new ErrorException("Erreur dans l'expression après la parenthèse", line);
            }

            // on vérifie s'il y a )
            if (sizeError == getErrors().size()) {
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Parenthèse fermante manquante ou à la mauvaise place", line);
                }
            }
        } catch (ErrorException e) {
            addError(e);
            cutTokensToLine(tokens, line);
        }

        return simpleExprParenthesis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("( )\n");
        res.append(expr.toString(indentation+1));
        return  res.toString();
    }
}


