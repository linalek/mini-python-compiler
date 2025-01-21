package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class Minus extends NonTerminal{
    private Binop binop;
    private UnaryExpr unaryExpr;

    public Minus() {
        this.binop = null;
        this.unaryExpr = null;
    }

    public void setUnaryExpr(UnaryExpr unaryExpr) {
        this.unaryExpr = unaryExpr;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }

    public UnaryExpr getUnaryExpr() {
        return unaryExpr;
    }
    public Binop getBinop() {
        return binop;
    }

    public static Minus read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Minus minus = new Minus();

        int line = tokens.getFirst().getLine();

        //on vérifie le -
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() == 2)) {
            minus.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de Minus");
        }
        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                minus.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Expression incorrecte après un -", line));
                cutTokensToLine(tokens,line);
            }
        } else {
            addError(new ErrorException("Expression incorrecte après un -", line));
            cutTokensToLine(tokens,line);
        }
        return minus;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append(binop.getValue());
        res.append("\n");
        res.append(unaryExpr.toString(indentation+1));
        return  res.toString();
    }
}
