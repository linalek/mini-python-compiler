package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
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

    public static ComparisonExprBis read(ArrayList<Token> tokens) {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ComparisonExprBis comparisonExprBis = new ComparisonExprBis();

        int line = tokens.getFirst().getLine();

        //on vérifie le comparateur
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() >=6 && tokens.getFirst().getCode() <=11)) {
            comparisonExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new ComparisonExprBis();
        }

        try{
            //on lit un addExpr
            int sizeErrors = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    comparisonExprBis.setAddExpr(AddExpr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après le comparateur " + comparisonExprBis.getBinop().getValue(), line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après un " + comparisonExprBis.getBinop().getValue(), line);
            }

            //on lit un comparisonExprBis que si le addExpr n'a pas fait d'erreur
            if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
                comparisonExprBis.setComparisonExprBis(ComparisonExprBis.read(tokens));
            }
        } catch (ErrorException error){
            addError(error);
            cutTokensToLine(tokens,line);
        }

        return comparisonExprBis;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if(!comparisonExprBis.isItEmpty()) {
            res.append("\t".repeat(indentation));
            res.append(comparisonExprBis.getBinop().getValue() + "\n");
            res.append(addExpr.toString(indentation + 1));
            res.append(comparisonExprBis.toString(indentation + 1));
        }
        else{
            res.append(addExpr.toString(indentation));
        }
        return res.toString();
    }
}