package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class ExprParenthesis extends NonTerminal{

    private ExprList exprList;

    public ExprParenthesis() {
        this.exprList = null;
    }

    public void setExprList(ExprList exprList) {
        this.exprList = exprList;
    }

    public ExprList getExprList() {
        return exprList;
    }

    public static ExprParenthesis read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprParenthesis exprParenthesis = new ExprParenthesis();
        int line = tokens.getFirst().getLine();

        //on vérifie le (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de ExprParenthesis");
        }

        try{
            //on lit un exprList
            int sizeError = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    exprParenthesis.setExprList(ExprList.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Erreur dans l'expression après la paranthèse", line);
                }
            } else {
                throw new ErrorException("Erreur dans l'expression après la paranthèse", line);
            }

            // on vérifie s'il y a )
            if (sizeError == getErrors().size()) {
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Paranthèse fermante manquante ou à la mauvaise place", line);
                }
            }

        } catch (ErrorException e) {
            addError(e);
            cutTokensToLine(tokens, line);
        }
        return exprParenthesis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("()\n");
        if (!exprList.isItEmpty()) {
            res.append(exprList.toString(indentation + 1));
        }
        return  res.toString();
    }
}

