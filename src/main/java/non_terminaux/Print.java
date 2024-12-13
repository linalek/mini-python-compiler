package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Print extends NonTerminal {
    private Expr expr;

    public Print(){
        expr = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }
    public Expr getExpr(){
        return expr;
    }

    public static Print read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Print print = new Print();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le token print
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 35) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal Print impossible : token print nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le token (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal Print impossible : ( nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit une Expr
        if (!tokens.isEmpty()) {
            try {
                print.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une Expr dans un non terminal Print impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal Print impossible : Expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le token )
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
                    tokens.removeFirst();
                } else {
                    tokens = copyTokens; //on revient à comme avant
                    throw new SyntaxException("Lecture d'un non terminal Print impossible : ) nécessaire, à la ligne : "+ tokens.getFirst().getLine());
                }
        return print;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("print\n");
        res.append(expr.toString(indentation+1));
        return  res.toString();
    }
}
