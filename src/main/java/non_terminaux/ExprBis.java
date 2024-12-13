package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class ExprBis extends NonTerminal implements CanBeEmpty, AlternativeRule{
    private SimpleExprBracket simpleExprBracket;
    private BinopExpr binopExpr;

    public ExprBis() {
        this.simpleExprBracket = null;
        this.binopExpr = null;
    }

    public void setSimpleExprBracket(SimpleExprBracket simpleExprBracket) {
        this.simpleExprBracket = simpleExprBracket;
    }

    public void setBinopExpr(BinopExpr binopExpr) {
        this.binopExpr = binopExpr;
    }

    @Override
    public NonTerminal findNotNull() {
        if (simpleExprBracket != null){
            return simpleExprBracket;
        }
        if (binopExpr != null){
            return binopExpr;
        }
        return null;
    }

    @Override
    public Boolean isItEmpty() {
        return simpleExprBracket == null && binopExpr == null;
    }

    public static ExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        ExprBis exprBis = new ExprBis();
        try {
            exprBis.setSimpleExprBracket(SimpleExprBracket.read(tokens));
        } catch (SyntaxException s1) {
            try {
                exprBis.setBinopExpr(BinopExpr.read(tokens));
            } catch (SyntaxException s2){
                return new ExprBis();
            }
        }
        return exprBis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (!isItEmpty()) {
            res.append(findNotNull().toString(indentation));
        }
        return  res.toString();
    }
}
