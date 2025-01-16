package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class OrExpr extends NonTerminal {
    private AndExpr andExpr;
    private OrExprBis orExprBis;

    public OrExpr() {
        this.andExpr = null;
        this.orExprBis = null;
    }

    public void setAndExpr(AndExpr andExpr) {
        this.andExpr = andExpr;
    }

    public void setOrExprBis(OrExprBis orExprBis) {
        this.orExprBis = orExprBis;
    }

    @Override
    public NonTerminal findNotNull() {
        if (andExpr != null) {
            return andExpr;
        }
        if (orExprBis != null) {
            return orExprBis;
        }
        return null;
    }

    public static OrExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        OrExpr orExpr = new OrExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on lit un AndExpr
        try {
            orExpr.setAndExpr(AndExpr.read(tokens));
            System.out.println("AndExpr ok");
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExpr dans un orExpr impossible :" + e.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }

        // on lit un OrExprBis
        try {
            orExpr.setOrExprBis(OrExprBis.read(tokens));
            System.out.println("OrExprBis ok");
        } catch (SyntaxException e1) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un orExprBis dans un orExpr impossible :" + e1.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }
        return orExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("or_expr\n");
        res.append(this.findNotNull().toString(indentation+1));
        return res.toString();
    }
}
