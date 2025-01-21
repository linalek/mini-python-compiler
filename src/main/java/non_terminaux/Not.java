package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class Not extends NonTerminal{
    private UnaryExpr unaryExpr;

    public Not() {
        this.unaryExpr = null;
    }

    public void setUnaryExpr(UnaryExpr unaryExpr) {
        this.unaryExpr = unaryExpr;
    }


    public UnaryExpr getUnaryExpr() {
        return unaryExpr;
    }

    public static Not read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Not not = new Not();

        int line = tokens.getFirst().getLine();

        //on vérifie le token not
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 36) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de Not");
        }

        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                not.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Expression incorrecte après un not", line));
                cutTokensToLine(tokens,line);
            }
        } else {
            addError(new ErrorException("Expression incorrecte après un not", line));
            cutTokensToLine(tokens,line);
        }

        return not;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("not\n");
        res.append(unaryExpr.toString(indentation+1));
        return  res.toString();
    }
}
