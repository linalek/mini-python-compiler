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


    public static AndExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        AndExpr andExpr = new AndExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on lit un notExpr
        if (!tokens.isEmpty()) {
            try {
                andExpr.setNotExpr(NotExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un notExpr dans un andExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExpr impossible : notExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un andExprBis
        if (!tokens.isEmpty()) {
            try {
                andExpr.setAndExprBis(AndExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une andExprBis dans un andExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExpr impossible : andExprBis nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }
        return andExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (!andExprBis.isItEmpty()) {
            res.append("and\n");
        }
        res.append(notExpr.toString(indentation + 1));
        if (!andExprBis.isItEmpty()) {
            res.append(andExprBis.toString(indentation + 1));
        }
        return res.toString();
    }
}
