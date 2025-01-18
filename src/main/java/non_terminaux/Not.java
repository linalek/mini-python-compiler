package non_terminaux;

import compiler.SyntaxException;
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

    public static Not read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Not not = new Not();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le token not
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 36) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal not impossible : token not nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                not.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une unaryExpr dans un non terminal not impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal not impossible : expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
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
