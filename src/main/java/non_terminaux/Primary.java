package non_terminaux;

import compiler.SyntaxException;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class Primary extends NonTerminal implements AlternativeRule {
    private Ident ident;
    private Const myconst;
    private SimpleExprParenthesis simpleExprParenthesis;
    private SimpleExprBracket simpleExprBracket;

    public Primary(){
        this.ident=null;
        this.myconst=null;
        this.simpleExprParenthesis=null;
        this.simpleExprBracket=null;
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
        if (myconst != null) {
            return myconst;
        }
        if (simpleExprBracket != null) {
            return simpleExprBracket;
        }
        if (simpleExprParenthesis != null) {
            return simpleExprParenthesis;
        }
        return null;
    }


    public static Primary read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read " + new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Primary primary = new Primary();
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 41) {

            tokens.removeFirst();
        }
        else {
            try{
                primary.setConst(Const.read(tokens));
            } catch (SyntaxException e1){
                try {
                    primary.setSimpleExprBracket(SimpleExprBracket.read(tokens));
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

        if (this.findNotNull()==null){
              return ident.toString(indentation);
        }
        else {
            return this.findNotNull().toString(indentation);
        }
    }
}

