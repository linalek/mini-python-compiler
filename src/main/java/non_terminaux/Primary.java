package non_terminaux;

import compiler.NotThisRule;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class Primary extends NonTerminal implements AlternativeRule {
    private Ident ident;
    private Const myconst;
    private SimpleExprParenthesis simpleExprParenthesis;
    private ExprParenthesis exprParenthesis;
    private SimpleExprBracket simpleExprBracket;
    private ExprBracket exprBracket;

    public Primary(){
        this.ident=null;
        this.myconst=null;
        this.simpleExprParenthesis=null;
        this.exprParenthesis=null;
        this.simpleExprBracket=null;
        this.exprBracket =null;
    }

    public void setIdent(Ident ident) {
        this.ident = ident;
    }

    public void setConst(Const myconst) {
        this.myconst = myconst;
    }

    public void setSimpleExprBracket(SimpleExprBracket simpleExprBracket) {
        this.simpleExprBracket = simpleExprBracket;
    }

    public void setSimpleExprParenthesis(SimpleExprParenthesis simpleExprParenthesis) {
        this.simpleExprParenthesis = simpleExprParenthesis;
    }

    public void setExprBracket(ExprBracket exprBracket) {
        this.exprBracket = exprBracket;
    }

    public void setExprParenthesis(ExprParenthesis exprParenthesis) {
        this.exprParenthesis = exprParenthesis;
    }

    public Const getConst() {
        return myconst;
    }

    public Ident getIdent() {
        return ident;
    }

    public SimpleExprBracket getSimpleExprBracket() {
        return simpleExprBracket;
    }

    public SimpleExprParenthesis getSimpleExprParenthesis() {
        return simpleExprParenthesis;
    }
    @Override
    public NonTerminal findNotNull() {
        if (ident==null) {
            if (myconst != null) {
                return myconst;
            }
            if (simpleExprBracket != null) {
                return simpleExprBracket;
            }
            if (simpleExprParenthesis != null) {
                return simpleExprParenthesis;
            }
        }
        else {
            if (exprBracket != null) {
                return exprBracket;
            }
            if (exprParenthesis != null) {
                return exprParenthesis;
            }

        }
        return null;
    }


    public static Primary read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Primary primary = new Primary();

        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 41) {
            primary.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
            try{
                primary.setSimpleExprBracket(SimpleExprBracket.read(tokens));
            } catch (NotThisRule e) {
                try {
                    primary.setSimpleExprParenthesis(SimpleExprParenthesis.read(tokens));
                } catch (NotThisRule e2){
                    return primary;
                }
            }
        }
        else {
            try{
                primary.setConst(Const.read(tokens));
            } catch (NotThisRule e1){
                try {
                    primary.setExprBracket(ExprBracket.read(tokens));
                } catch (NotThisRule e2) {
                    try {
                        primary.setExprParenthesis(ExprParenthesis.read(tokens));
                    } catch (NotThisRule e3) {
                        throw new NotThisRule("Pas de primary");
                    }
                }
            }
        }
        return primary;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (!(ident==null)) {
            res.append(ident.toString(indentation));
        }
        if (findNotNull() != null) {
            res.append(findNotNull().toString(indentation));
        }
        return res.toString();
    }
}

