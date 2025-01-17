package non_terminaux;

import compiler.SyntaxException;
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

    public static Minus read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Minus minus = new Minus();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière
        //on vérifie le + ou -
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() == 1 || tokens.getFirst().getCode() == 2)) {
            minus.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un minus impossible : - nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                minus.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une unaryExpr dans un minus impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un minus impossible : unaryExpr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        return minus;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append(binop.getValue());
        res.append(unaryExpr.toString(indentation+1));
        return  res.toString();
    }
}
