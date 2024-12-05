package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class ExprParanthesis {
    private ArrayList<Expr> expr;
    private ExprBis exprBis;

    public ExprParanthesis() {
        this.expr = new ArrayList<>();
        this.exprBis = null;
    }

    public void addExpr(Expr expr) {
        this.expr.add(expr);
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public ArrayList<Expr> getExpr() {
        return expr;
    }
    public Expr getExpr(int i) {
        return expr.get(i);
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static ExprParanthesis read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}

