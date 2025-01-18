package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleExprBracket extends NonTerminal {

    private ExprList exprList;

    public SimpleExprBracket() {
        this.exprList = null;
    }

    public void setExprList(ExprList exprList) {
        this.exprList = exprList;
    }

    public ExprList getExprList() {
        return exprList;
    }

    public static SimpleExprBracket read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        SimpleExprBracket simpleExprBracket = new SimpleExprBracket();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le [
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : [ nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un exprList
        if (!tokens.isEmpty()) {
            try {
                simpleExprBracket.setExprList(ExprList.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une exprList dans un simpleExprBracket impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : exprList nécessaire après un [, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le ]
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un simpleExprBracket impossible : ] nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        return simpleExprBracket;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("[]\n");
        if (!exprList.isItEmpty()) {
            res.append(exprList.toString(indentation + 1));
        }
        return  res.toString();
    }
}
