package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class Expr implements AlternativeRule {
    private ConstExpr constExpr;
    private IdentWhat identWhat;
    private Minus minus;
    private Not not;
    private ExprBracket exprBracket;
    private SimpleExprParanthesis simpleExprParanthesis;

    public Expr() {
        this.constExpr = null;
        this.identWhat = null;
        this.minus = null;
        this.not = null;
        this.exprBracket = null;
        this.simpleExprParanthesis = null;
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

    public void setSimpleExprParanthesis(SimpleExprParanthesis simpleExprParanthesis) {
        this.simpleExprParanthesis = simpleExprParanthesis;
    }

    @Override
    public Object findNotNull() {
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
        if (simpleExprParanthesis != null) {
            return simpleExprParanthesis;
        }
        return null;
    }

    public static Expr read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
