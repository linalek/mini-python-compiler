package non_terminaux;

import compiler.SyntaxException;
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

    public static NotNotExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        NotNotExpr notNotExpr = new NotNotExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on vérifie le "not"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 36) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; // on revient à comme avant
            throw new SyntaxException("Lecture d'un notNotExpr impossible : not nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un notExpr
        if (!tokens.isEmpty()) {
            try {
                notNotExpr.setNotExpr(NotExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un notExpr dans un notNotExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un notNotExpr impossible : notExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }
        return notNotExpr;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("not\n");
        res.append(notExpr.toString(indentation+1));
        return res.toString();
    }
}
