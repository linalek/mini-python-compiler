package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class AndExpr extends NonTerminal {
    private NotExpr notExpr;
    private AndExprBis andExprBis;

    public AndExpr() {
        this.notExpr = null;
        this.andExprBis = null;
    }

    public void setNotExpr(NotExpr notExpr) {
        this.notExpr = notExpr;
    }

    public void setAndExprBis(AndExprBis andExprBis) {
        this.andExprBis = andExprBis;
    }

    @Override
    public NonTerminal findNotNull() {
        if (notExpr != null) {
            return notExpr;
        }
        if (andExprBis != null) {
            return andExprBis;
        }
        return null;
    }

    public static AndExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        AndExpr andExpr = new AndExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on lit un NotExpr
        try {
            andExpr.setNotExpr(NotExpr.read(tokens));
            System.out.println("NotExpr ok");
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un notExpr dans un andExpr impossible :" + e.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }

        // on lit un AndExprBis
        try {
            andExpr.setAndExprBis(AndExprBis.read(tokens));
            System.out.println("AndExprBis ok");
        } catch (SyntaxException e1) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExprBis dans un andExpr impossible :" + e1.getMessage() +
                    ", à la ligne : "+ tokens.getFirst().getLine());
        }
        return andExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("and_expr\n");
        res.append(this.findNotNull().toString(indentation+1));
        return res.toString();
    }
}
