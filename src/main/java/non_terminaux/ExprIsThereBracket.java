package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class ExprIsThereBracket extends NonTerminal {
    private Expr expr;
    private IsThereBracket isThereBracket;

    public ExprIsThereBracket() {
        this.expr = null;
        this.isThereBracket = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setIsThereBracket(IsThereBracket isThereBracket){
        this.isThereBracket = isThereBracket;
    }

    public Expr getExpr(){
        return this.expr;
    }
    public IsThereBracket getIsThereBracket(){
        return this.isThereBracket;
    }

    public static ExprIsThereBracket read(ArrayList<Token> tokens) throws NotThisRule{
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int line = tokens.getFirst().getLine();

        ExprIsThereBracket exprIsThereBracket = new ExprIsThereBracket();

        int sizeErrors = getErrors().size();

        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                exprIsThereBracket.setExpr(Expr.read(tokens));
            } catch (Exception e) {
                throw new NotThisRule("Pas de ExprIsThereBracket");
            }
        } else {
            throw new NotThisRule("Pas de ExprIsThereBracket");
        }

        //on est dans un ExprisThereBracket
        if (getErrors().size() == sizeErrors) {
            //on lit un isThereBracket ou pas que si la lecture du expr c'est bien passé
            exprIsThereBracket.setIsThereBracket(IsThereBracket.read(tokens));
        }

        return exprIsThereBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (isThereBracket != null) {
            res.append(this.expr.toString(indentation));
        }
        else {
            res.append("\t".repeat(indentation));
            res.append("exprIsThereBracket\n");
            res.append(this.expr.toString(indentation+1));
            res.append(this.isThereBracket.toString(indentation+1));
        }
        return  res.toString();
    }
}
