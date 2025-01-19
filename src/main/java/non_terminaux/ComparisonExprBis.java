package non_terminaux;

import compiler.SyntaxException;
import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class ComparisonExprBis extends NonTerminal implements CanBeEmpty {
    private Binop binop;
    private AddExpr addExpr;
    private ComparisonExprBis comparisonExprBis;


    public ComparisonExprBis() {
        this.addExpr = null;
        this.binop = null;
        this.comparisonExprBis = null;
    }

    @Override
    public Boolean isItEmpty(){
        return addExpr == null && binop == null;
    }

    public void setAddExpr(AddExpr addExpr) {
        this.addExpr = addExpr;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }
    public void setComparisonExprBis(ComparisonExprBis comparisonExprBis) {
        this.comparisonExprBis = comparisonExprBis;
    }

    public Binop getBinop() {
        return binop;
    }

    public static ComparisonExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExprBis comparisonExprBis = new ComparisonExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); // s'il faut revenir en arrière

        //on vérifie le comparateur
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() >=6 || tokens.getFirst().getCode() <=11)) {
            comparisonExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new ComparisonExprBis();
        }

        //on lit un addExpr
        if (!tokens.isEmpty()) {
            try {
                comparisonExprBis.setAddExpr(AddExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un AddExpr dans un comparisonExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un comparisonExprBis impossible : addExpr nécessaire après un comparateur, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un comparisonExprBis
        if (!tokens.isEmpty()) {
            try {
                comparisonExprBis.setComparisonExprBis(ComparisonExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un comparisonExprBis dans un comparisonExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un comparisonExprBis impossible : comparisonExprBis nécessaire après un comparateur, à la ligne : "+ tokens.getFirst().getLine());
        }
        return comparisonExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(addExpr.toString(indentation));
        if (!comparisonExprBis.isItEmpty()) {
            res.append(comparisonExprBis.toString(indentation));
        }
        return res.toString();
    }
}