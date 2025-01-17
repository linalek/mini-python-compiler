package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class UnaryExpr extends NonTerminal implements AlternativeRule{
    private Minus minus;
    private Not not;
    private Primary primary;

    public UnaryExpr() {
        minus=null;
        not=null;
        primary=null;
    }

    public Minus getMinus() {
        return minus;
    }

    public Not getNot() {
        return not;
    }

    public Primary getPrimary() {
        return primary;
    }
    public void setMinus(Minus minus) {
        this.minus = minus;
    }
    public void setNot(Not not) {
        this.not = not;
    }

    public void setPrimary(Primary primary) {
        this.primary = primary;
    }

    @Override
    public NonTerminal findNotNull() {
        if (minus != null) {
            return minus;
        }
        if (not != null) {
            return not;
        }
        if (primary != null) {
            return primary;
        }
        return null;
    }

    public static UnaryExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        UnaryExpr unaryExpr = new UnaryExpr();
        try {
            unaryExpr.setNot(Not.read(tokens));
        } catch (SyntaxException e) {
            try {
                unaryExpr.setMinus(Minus.read(tokens));
            } catch (SyntaxException e1) {
                try {
                    unaryExpr.setPrimary(Primary.read(tokens));
                } catch (SyntaxException e2) {
                    throw new SyntaxException("Lecture d'une unaryExpr impossible, à la ligne : " + tokens.getFirst().getLine());
                }
            }
        }
        return unaryExpr;
    }
    public String toString(int indentation) {
        return  findNotNull().toString(indentation);
    }
}
}
