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


    public static OrExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        OrExpr orExpr = new OrExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        //on lit un andExpr
        if (!tokens.isEmpty()) {
            try {
                orExpr.setAndExpr(AndExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un andExpr dans un orExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un orExpr impossible : andExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un orExprBis
        if (!tokens.isEmpty()) {
            try {
                orExpr.setOrExprBis(OrExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un orExprBis dans un orExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un orExpr impossible : orExprBis nécessaire après un andExpr, à la ligne : "+ tokens.getFirst().getLine());
        }
        return orExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();

        if (!orExprBis.isItEmpty()) {
            res.append("or\n");
        }
        res.append(andExpr.toString(indentation + 1));
        if (!orExprBis.isItEmpty()) {
            res.append(orExprBis.toString(indentation + 1));
        }
        return res.toString();
    }
}
