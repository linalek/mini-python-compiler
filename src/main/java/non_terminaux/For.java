package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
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

    public static For read(ArrayList<Token> tokens) throws NotThisRule{
        int line = tokens.getFirst().getLine();

        For myfor = new For();

        //on vérifie le token for
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 26) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de For");
        }
        //on sait qu'on est dans un for

        try{
            //on vérifie s'il y a un ident
            if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
                myfor.setIdent((Ident) tokens.getFirst());
                tokens.removeFirst();
            } else {
                throw new ErrorException("Itérateur mal déclaré dans le for", line);
            }
            //on vérifie le in
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 27) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Mot clé in manquant après l'itérateur", line);
            }
            //on lit une expr
            int sizeError = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    myfor.setExpr(Expr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après le in", line);
                }
            } else {
                throw new ErrorException("Instruction for incorrecte, expression nécessaire", line);
            }
            //on vérifie le :
            if (sizeError == getErrors().size()) {
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Deux points manquants ou mal placés après le for", line);
                }
            }
        } catch (ErrorException error){
            addError(error);
            cutTokensToLine(tokens, line);
        }


        //on lit une suite
        if (!tokens.isEmpty()) {
            try {
                myfor.setSuite(Suite.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Instructions dans le for vides", line));
            }
        } else {
            addError(new ErrorException("Instructions dans le for vides", line));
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
