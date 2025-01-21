package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
import terminaux.Token;

import java.util.ArrayList;

public class If extends NonTerminal{
    private Expr expr;
    private Suite suite;
    private IsThereElse isThereElse;

    public If(){
        expr = null;
        suite = null;
        isThereElse = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setSuite(Suite suite){
        this.suite = suite;
    }

    public void setIsThereElse(IsThereElse isThereElse) {
        this.isThereElse = isThereElse;
    }
    public Expr getExpr(){
        return expr;
    }
    public Suite getSuite(){
        return suite;
    }
    public IsThereElse getIsThereElse(){
        return isThereElse;
    }

    public static If read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int line = tokens.getFirst().getLine();

        If myif = new If();

        //on vérifie le token if
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 23) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de if");
        }
        //on sait qu'on est dans un if
        try{
            //on lit un expr
            if (!tokens.isEmpty()) {
                try {
                    myif.setExpr(Expr.read(tokens));
                    System.out.println("expr ok\n");
                } catch (Exception e) {
                    throw new ErrorException("Lecture d'un expr dans un non terminal If impossible :" + e.getMessage() + ", à la ligne : ", line);
                }
            } else {
                throw new ErrorException("Lecture d'un non terminal If impossible : expr nécessaire, à la ligne : ", line);
            }
            //on vérifie le :
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Deux points manquants ou mal placés après la condition ", line);
            }
        } catch (ErrorException error){
            addError(error);
            //on saute les tokens jusqu'à la prochaine ligne
            cutTokensToLine(tokens, line);
        }

        //on lit une suite
        if (!tokens.isEmpty()) {
            try {
                myif.setSuite(Suite.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Instructions dans le if vides", line));
            }
        } else {
            addError(new ErrorException("Instructions dans le if vides", line));
        }

        myif.setIsThereElse(IsThereElse.read(tokens));

        return myif;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("if\n");
        res.append(expr.toString(indentation+1));
        res.append(suite.toString(indentation+1));
        res.append(isThereElse.toString(indentation+1));
        return  res.toString();
    }
}
