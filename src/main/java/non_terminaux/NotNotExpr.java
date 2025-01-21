package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class NotNotExpr extends NonTerminal {

    private NotExpr notExpr;

    public NotNotExpr() {
        this.notExpr = null;
    }

    public void setNotExpr(NotExpr notExpr) {
        this.notExpr = notExpr;
    }

    public static NotNotExpr read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        NotNotExpr notNotExpr = new NotNotExpr();

        int line = tokens.getFirst().getLine();

        // on vérifie le "not"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 36) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de NotNotExpr");
        }

        //on continue car on sait que l'on est dans un NotNotExpr
        // on lit un notExpr
        if (!tokens.isEmpty()) {
            try {
                notNotExpr.setNotExpr(NotExpr.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Expression incorrecte après un not", line));
                cutTokensToLine(tokens,line);
            }
        } else {
            addError(new ErrorException("Expression incorrecte après un not", line));
            cutTokensToLine(tokens, line);
        }
        return notNotExpr;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("not\n");
        res.append(notExpr.toString(indentation+1));
        return res.toString();
    }
}
