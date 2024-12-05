package non_terminaux;

import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class BinopExpr {
    private Binop binop;
    private Expr expr;
    private ExprBis exprBis;

    public BinopExpr() {
        this.binop = null;
        this.expr = null;
        this.exprBis = null;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public Binop getBinop() {
        return binop;
    }
    public Expr getExpr() {
        return expr;
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static BinopExpr read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
