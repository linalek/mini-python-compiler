package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class NotExpr extends NonTerminal {
    private NotExpr notExpr;
    private ComparisonExpr comparisonExpr;

    public NotExpr() {
        this.notExpr = null;
        this.comparisonExpr = null;
    }

    public void setNotExpr(NotExpr notExpr) {
        this.notExpr = notExpr;
    }

    public void setComparisonExpr(AndExprBis andExprBis) {
        this.comparisonExpr = comparisonExpr;
    }

    @Override
    public NonTerminal findNotNull() {
        if (notExpr != null) {
            return notExpr;
        }
        if (comparisonExpr != null) {
            return comparisonExpr;
        }
        return null;
    }

    public static NotExpr read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        NotExpr notExpr = new NotExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        try {
            // on vérifie le "not"
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 36) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
                throw new SyntaxException("Lecture d'un notExpr impossible : not nécessaire, à la ligne : " + tokens.getFirst().getLine());
            }

            // on lit un notExpr
            if (!tokens.isEmpty()) {
                try {
                    notExpr.setNotExpr(NotExpr.read(tokens));
                } catch (SyntaxException e) {
                    tokens = copyTokens;
                    throw new SyntaxException("Lecture d'une notExpr dans un NotExpr impossible :" + e.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
                }
            } else {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un NotExpr impossible : notExpr nécessaire, à la ligne : " + tokens.getFirst().getLine());
            }
            System.out.println("NotExpr ok");
        } catch (SyntaxException e1){
                // on lit un comparisonExpr
                try {
                    notExpr.setComparisonExpr(ComparisonExpr.read(tokens));
                } catch (SyntaxException e2) {
                    tokens = copyTokens;
                    throw new SyntaxException("Lecture d'une comparisonExpr dans un NotExpr impossible :" +
                            e2.getMessage() + ", à la ligne : " + tokens.getFirst().getLine());
                }
            }
        return notExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("not\n");
        res.append(this.findNotNull().toString(indentation+1));
        return res.toString();
    }
}
