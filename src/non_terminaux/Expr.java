package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class Expr extends NonTerminal implements AlternativeRule {
    private ConstExpr constExpr;
    private IdentWhat identWhat;
    private Minus minus;
    private Not not;
    private ExprBracket exprBracket;
    private SimpleExprParenthesis simpleExprParenthesis;

    public Expr() {
        this.constExpr = null;
        this.identWhat = null;
        this.minus = null;
        this.not = null;
        this.exprBracket = null;
        this.simpleExprParenthesis = null;
    }

    public void setConstExpr(ConstExpr constExpr) {
        this.constExpr = constExpr;
    }

    public void setIdentWhat(IdentWhat identWhat) {
        this.identWhat = identWhat;
    }

    public void setMinus(Minus minus) {
        this.minus = minus;
    }

    public void setNot(Not not) {
        this.not = not;
    }

    public void setExprBracket(ExprBracket exprBracket) {
        this.exprBracket = exprBracket;
    }

    public void setSimpleExprParenthesis(SimpleExprParenthesis simpleExprParenthesis) {
        this.simpleExprParenthesis = simpleExprParenthesis;
    }

    @Override
    public NonTerminal findNotNull() {
        if (constExpr != null) {
            return constExpr;
        }
        if (identWhat != null) {
            return identWhat;
        }
        if (minus != null) {
            return minus;
        }
        if (not != null) {
            return not;
        }
        if (exprBracket != null) {
            return exprBracket;
        }
        if (simpleExprParenthesis != null) {
            return simpleExprParenthesis;
        }
        return null;
    }

    public static Expr read(ArrayList<Token> tokens) throws SyntaxException {
        Expr expr = new Expr();
        try{
            expr.setConstExpr(ConstExpr.read(tokens));
        } catch (SyntaxException e) {
            expr.setIdentWhat(IdentWhat.read(tokens));
            try {
                expr.setMinus(Minus.read(tokens));
            } catch (SyntaxException e1) {
                expr.setNot(Not.read(tokens));
                try {
                    expr.setExprBracket(ExprBracket.read(tokens));
                } catch (SyntaxException e2) {
                    try {
                        expr.setSimpleExprParenthesis(SimpleExprParenthesis.read(tokens));
                    } catch (SyntaxException e3) {
                        throw new SyntaxException("Lecture d'une expr impossible");
                    }
                }
            }
        }

        return expr;
    }
    public String toString(int indentation) {
        Object theRealObject=findNotNull();
        return  theRealObject.toString(indentation);
    }
}
