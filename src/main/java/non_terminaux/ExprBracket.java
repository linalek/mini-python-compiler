package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class ExprBracket extends NonTerminal {

    private ExprList exprList;

    public ExprBracket() {
        this.exprList = null;
    }

    public void setExprList(ExprList exprList) {
        this.exprList = exprList;
    }

    public ExprList getExprList() {
        return exprList;
    }

    public static ExprBracket read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprBracket exprBracket = new ExprBracket();
        int line = tokens.getFirst().getLine();

        //on vérifie le [
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de ExprBracket");
        }

        try{
            //on lit un exprList
            int sizeError = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    exprBracket.setExprList(ExprList.read(tokens));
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
        return exprBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("List\n");
        if (!exprList.isItEmpty()) {
            res.append(exprList.toString(indentation + 1));
        }
        return  res.toString();
    }
}
