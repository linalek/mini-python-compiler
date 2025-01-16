package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ComparisonExprBis extends NonTerminal {
    private AddExpr addExpr;
    private ComparisonExprBis comparisonExprBis;

    public ComparisonExprBis() {
        this.addExpr = null;
        this.comparisonExprBis = null;
    }

    public void setAddExpr(AddExpr addExpr) {
        this.addExpr = addExpr;
    }

    public void setComparisonExprBis(ComparisonExprBis comparisonExprBis) {
        this.comparisonExprBis = comparisonExprBis;
    }

    @Override
    public NonTerminal findNotNull() {
        if (addExpr != null) {
            return addExpr;
        }
        if (comparisonExprBis != null) {
            return comparisonExprBis;
        }
        return null;
    }

    public static ComparisonExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExprBis comparisonExprBis = new ComparisonExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        try {
            // on lit "=="
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 11) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit "!="
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 10) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit "<"
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 8) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit ">"
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 9) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit "<="
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 6) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit ">="
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 7) {
                tokens.removeFirst();
            } else {
                tokens = copyTokens; // on revient à comme avant
            }

            // on lit un AddExpr
            try {
                comparisonExprBis.setAddExpr(AddExpr.read(tokens));
                System.out.println("AddExpr ok");
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un addExpr dans un ComparisonExpr impossible :" + e.getMessage() +
                        ", à la ligne : " + tokens.getFirst().getLine());
            }

            // on lit un ComparisonExprBis
            try {
                comparisonExprBis.setComparisonExprBis(ComparisonExprBis.read(tokens));
                System.out.println("ComparisonExprBis ok");
            } catch (SyntaxException e1) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un comparisonExprBis dans un ComparisonExpr impossible :" + e1.getMessage() +
                        ", à la ligne : " + tokens.getFirst().getLine());
            }
            System.out.println("( \"==\" | \"!=\" | \"<\" | \">\" | \"<=\" | \">=\" )\n" +
                    "                        <add_expr> <comparison_expr'> Ok");
        }
            catch (SyntaxException e1) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un addExpr ou ComparisonExpr dans unComparisonExprBis impossible :"
                        + e1.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        return comparisonExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("comparison_expr_bis\n");
        res.append(this.findNotNull().toString(indentation+1));
        return res.toString();
    }
}