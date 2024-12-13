package non_terminaux;

import compiler.SyntaxException;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class Affectation extends NonTerminal{
    private Ident ident;
    private Expr expr;

    public Affectation() {
        this.ident = null;
        this.expr = null;
    }

    public void setIdent(Ident ident) {
        this.ident = ident;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Ident getIdent() {
        return this.ident;
    }

    public Expr getExpr() {
        return this.expr;
    }

    public static Affectation read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);
        Affectation affectation = new Affectation();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie s'il y a un ident
        if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
            affectation.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
        } else {
            //on revient à comme avant chaque throw car on n'a pas réussi à lire l'affectation
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une affectation impossible : ident nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le =
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 50) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une affectation impossible : = après ident nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un expr
        if (!tokens.isEmpty()) {
            try {
                affectation.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une expr dans une affectation impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une affectation impossible : expr nécessaire après un =, à la ligne : "+ tokens.getFirst().getLine());
        }

        return affectation;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("=\n");
        res.append(ident.toString(indentation+1));
        res.append(expr.toString(indentation+1));
        return  res.toString();
    }
}

