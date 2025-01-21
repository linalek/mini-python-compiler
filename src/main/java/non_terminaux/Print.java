package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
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

    public static Print read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Print print = new Print();

        int line = tokens.getFirst().getLine();

        //on vérifie le token print
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 35) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de Print");
        }
        //on est dans le print, on essaye de lire le reste
        try{
            //on vérifie le token (
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Erreur de syntaxe à l'appel de la fonction print", line);
            }
            //on lit une Expr
            if (!tokens.isEmpty()) {
                try {
                    print.setExpr(Expr.read(tokens));
                } catch (Exception e) {
                    throw new ErrorException("Erreur de syntaxe à l'appel de la fonction print : paramètres manquants ou incorrects", line);
                }
            } else {
                throw new ErrorException("Erreur de syntaxe à l'appel de la fonction print : paramètres manquants ou incorrects", line);
            }
            //on vérifie le token )
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Parenthèse fermante manquante ou à la mauvaise place (1 seul paramètre autorisé pour print)", line);
            }
        } catch (ErrorException e){
            addError(e);
            cutTokensToLine(tokens, line);
        }

        return print;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("call\n");
        res.append("\t".repeat(indentation+1));
        res.append("print\n");
        res.append("\t".repeat(indentation+1));
        res.append("listParams\n");
        res.append(expr.toString(indentation+2));
        return  res.toString();
    }
}
