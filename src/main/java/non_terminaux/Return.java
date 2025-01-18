package non_terminaux;

import compiler.NotThisRule;
import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Return extends NonTerminal{
    private Expr expr;

    public Return(){
        this.expr = null;
    }

    public void setExpr(Expr expr){
        this.expr = expr;
    }

    public Expr getExpr(){
        return this.expr;
    }

    public static Return read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int line = tokens.getFirst().getLine();

        Return myreturn = new Return();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière
        //on vérifie le token return
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 28) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de Return");
        }
        //on lit une Expr
        try{
            if (!tokens.isEmpty()) {
                try {
                    myreturn.setExpr(Expr.read(tokens));
                } catch (NotThisRule e) {
                    throw new SyntaxException("Valeur de retour invalide", line);
                }
            } else {
                throw new SyntaxException("Valeur de retour invalide", line);
            }
        } catch (SyntaxException error){
            addError(error);
            cutTokensToLine(tokens, line);
        }


        return myreturn;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("return\n");
        res.append(this.expr.toString(indentation+1));
        return  res.toString();
    }
}
