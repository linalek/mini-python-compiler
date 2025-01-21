package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprBracket extends NonTerminal{
    private Expr expr;

    public SimpleExprBracket() {
        this.expr = null;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Expr getExpr() {
        return this.expr;
    }

    public static SimpleExprBracket read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int line = tokens.getFirst().getLine();

        SimpleExprBracket simpleExprBracket = new SimpleExprBracket();

        // on vérifie s'il y a [
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de SimpleExprBracket");
        }

        try{
            //on lit un expr
            int sizeError = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    simpleExprBracket.setExpr(Expr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Erreur dans l'expression après le crochet", line);
                }
            } else {
                throw new ErrorException("Erreur dans l'expression après le crochet", line);
            }

            // on vérifie s'il y a ]
            if (sizeError == getErrors().size()) {
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Crochet fermant manquant ou à la mauvaise place", line);
                }
            }

        } catch (ErrorException e) {
            addError(e);
            cutTokensToLine(tokens, line);
        }

        return simpleExprBracket;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("List\n");
        res.append(expr.toString(indentation+1));
        return  res.toString();
    }
}