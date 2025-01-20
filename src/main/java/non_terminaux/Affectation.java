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

    public static Affectation read(ArrayList<Token> tokens) {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);
        Affectation affectation = new Affectation();

        int line = tokens.getFirst().getLine();

        try{
            //on vérifie s'il y a un ident
            if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
                affectation.setIdent((Ident) tokens.getFirst());
                tokens.removeFirst();
            } else {
                throw new SyntaxException("Lecture de l'affectation impossible : identificateur non reconnu", line);
            }

            //on vérifie le =
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 50) {
                tokens.removeFirst();
            } else {
                throw new SyntaxException("Lecture d'une affectation impossible : = après ident nécessaire", line);
            }

            //on lit un expr
            if (!tokens.isEmpty()) {
                try {
                    affectation.setExpr(Expr.read(tokens));
                } catch (Exception e) {
                    throw new SyntaxException("Expression incorrecte après le =", line);
                }
            } else {
                throw new SyntaxException("Expression incorrecte après le =", line);
            }
        } catch (SyntaxException syntaxException) {
            addError(syntaxException);
            cutTokensToLine(tokens, line);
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

