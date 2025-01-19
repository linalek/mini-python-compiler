package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class AndExprBis extends NonTerminal implements CanBeEmpty {
    private NotExpr notExpr;
    private AndExprBis andExprBis;

    public AndExprBis() {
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
    public Boolean isItEmpty() {
        return notExpr == null && andExprBis == null;
    }

    public static AndExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        AndExprBis andExprBis = new AndExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on vérifie le "and"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 30) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; // on revient à comme avant
            throw new SyntaxException("Lecture d'un andExprBis impossible : and nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un notExpr
        if (!tokens.isEmpty()) {
            try {
                andExprBis.setNotExpr(NotExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un notExpr dans un andExprBis impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExprBis impossible : notExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un andExprBis
        if (!tokens.isEmpty()) {
            try {
                andExprBis.setAndExprBis(AndExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une andExprBis dans un andExprBis impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un andExprBis impossible : andExprBis nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }
        return andExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(notExpr.toString(indentation));
        if (!andExprBis.isItEmpty()) {
            res.append(andExprBis.toString(indentation));
        }
        return res.toString();
    }
}
