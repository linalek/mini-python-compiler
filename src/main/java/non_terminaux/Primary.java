package non_terminaux;

import compiler.SyntaxException;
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

    public ExprBracket getSimpleExprBracket() {
        return exprBracket;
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
            if (exprBracket != null) {
                return exprBracket;
            }
            if (simpleExprParenthesis != null) {
                return simpleExprParenthesis;
            }
        }
        else {
            if (simpleExprBracket != null) {
                return simpleExprBracket;
            }
            if (exprParenthesis != null) {
                return exprParenthesis;
            }
        }
        return null;
    }


    public static Primary read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Primary primary = new Primary();
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 41) {
            primary.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
            try{
                primary.setSimpleExprBracket(SimpleExprBracket.read(tokens));
            } catch (SyntaxException e) {
                primary.setExprParenthesis(ExprParenthesis.read(tokens));
            }
        }
        else {
            try{
                primary.setConst(Const.read(tokens));
            } catch (SyntaxException e1){
                try {
                    primary.setExprBracket(ExprBracket.read(tokens));
                } catch (SyntaxException e2) {
                    try {
                        primary.setSimpleExprParenthesis(SimpleExprParenthesis.read(tokens));
                    } catch (SyntaxException e3) {
                        throw new SyntaxException("Lecture d'un primary impossible, à la ligne : "+ tokens.getFirst().getLine());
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
        res.append(findNotNull().toString(indentation));
        return res.toString();
    }
}

