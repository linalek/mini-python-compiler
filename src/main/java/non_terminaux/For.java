package non_terminaux;

import compiler.SyntaxException;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class For extends NonTerminal{
    private Ident ident;
    private Expr expr;
    private Suite suite;

    public For(){
        this.ident = null;
        this.expr = null;
        this.suite = null;
    }

    public void setIdent(Ident ident){
        this.ident = ident;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public void setSuite(Suite suite){
        this.suite = suite;
    }
    public Ident getIdent(){
        return this.ident;
    }
    public Expr getExpr(){
        return this.expr;
    }
    public Suite getSuite(){
        return this.suite;
    }

    public static For read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        For myfor = new For();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière
        //on vérifie le token for
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 26) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal For impossible : token for nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie s'il y a un ident
        if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
            myfor.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
        } else {
            //on revient à comme avant chaque throw car on n'a pas réussi à lire l'affectation
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal For impossible : ident nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le in
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 27) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal For impossible : in nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit une expr
        if (!tokens.isEmpty()) {
            try {
                myfor.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans un non terminal For impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal For impossible : expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le :
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal For impossible : : nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un suite
        if (!tokens.isEmpty()) {
            try {
                myfor.setSuite(Suite.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une suite dans un non terminal For impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal For impossible : suite nécessaire), à la ligne : "+ tokens.getFirst().getLine());
        }
        return myfor;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("for\n");
        res.append(ident.toString(indentation+1));
        res.append(expr.toString(indentation+1));
        res.append(suite.toString(indentation+1));
        return  res.toString();
    }
}
