package non_terminaux;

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

    public static Return read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Return myreturn = new Return();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière
        //on vérifie le token return
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 28) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un non terminal return impossible : token return nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit une Expr
        if (!tokens.isEmpty()) {
            try {
                myreturn.setExpr(Expr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une Expr dans un non terminal return impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un non terminal return impossible : Expr nécessaire, à la ligne : "+ tokens.getFirst().getLine());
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
