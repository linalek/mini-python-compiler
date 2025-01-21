package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class OrExprBis extends NonTerminal implements CanBeEmpty {
    private AndExpr andExpr;
    private OrExprBis orExprBis;

    public OrExprBis() {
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
    public Boolean isItEmpty() {
        return andExpr == null && orExprBis == null;
    }


    public static OrExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        OrExprBis orExprBis = new OrExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        // on vérifie le "or"
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 31) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; // on revient à comme avant
            throw new SyntaxException("Lecture d'un orExprBis impossible : or nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un andExpr
        if (!tokens.isEmpty()) {
            try {
                orExprBis.setAndExpr(AndExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une andExpr dans un OrExprBis impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un OrExprBis impossible : andExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        // on lit un orExprBis
        if (!tokens.isEmpty()) {
            try {
                orExprBis.setOrExprBis(OrExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une orExprBis dans un OrExprBis impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un OrExprBis impossible : orExprBis nécessaire, à la ligne : " + tokens.getFirst().getLine());
        }

        return orExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(andExpr.toString(indentation));
        if (!orExprBis.isItEmpty()) {
            res.append(orExprBis.toString(indentation));
        }
        return res.toString();
    }
}
