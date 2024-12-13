package non_terminaux;

import compiler.SyntaxException;
import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class BinopExpr extends NonTerminal{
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
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        BinopExpr binopExpr = new BinopExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

         //on lit un binop
         if (!tokens.isEmpty() && tokens.getFirst() instanceof Binop) {
            binopExpr.setBinop((Binop)tokens.removeFirst());
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une binOpExpr impossible : binOp nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        // on lit un expr
        if (!tokens.isEmpty()) {
            try {
                binopExpr.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans une binOpExpr impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une binOpExpr impossible : expr nécessaire après un binOp, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un exprBis
        if (!tokens.isEmpty()) {
            try {
                binopExpr.setExprBis(ExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une exprBis dans une binOpExpr impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une binOpExpr impossible : exprBis nécessaire après expr, à la ligne : "+ tokens.getFirst().getLine());
        }

        return binopExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append(this.binop.getValue() + "\n");
        res.append(expr.toString(indentation+1));
        res.append(exprBis.toString(indentation+1));
        return res.toString();
    }
}
