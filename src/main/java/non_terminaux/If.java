package non_terminaux;

import compiler.SyntaxException;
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

    public static If read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        If myif = new If();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière
        //on vérifie le token if
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 23) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal If impossible : token if nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                myif.setExpr(Expr.read(tokens));
                System.out.println("expr ok\n");
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un expr dans un non terminal If impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal If impossible : expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le :
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une line impossible : NEWLINE après simple_stmt nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un suite
        if (!tokens.isEmpty()) {
            try {
                myif.setSuite(Suite.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une suite dans un non terminal If impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal If impossible : suite nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un isThereElse
        try{
            myif.setIsThereElse(IsThereElse.read(tokens));
        } catch (SyntaxException e){
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un isThereElse dans un non terminal If impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }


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
