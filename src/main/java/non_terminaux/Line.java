package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Line extends NonTerminal {
    private SimpleStmt simpleStmt;

    public Line(){
        this.simpleStmt = null;
    }

    public void setSimpleStmt(SimpleStmt simpleStmt) {
        this.simpleStmt = simpleStmt;
    }
    public SimpleStmt getSimpleStmt() {
        return simpleStmt;
    }

    public static Line read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Line line = new Line();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on lit un simple_stmt
        if (!tokens.isEmpty()) {
            try {
                line.setSimpleStmt(SimpleStmt.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un simple_stmt dans une line impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une line impossible : simple_stmt nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on vérifie le NEWLINE
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 20) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'une line impossible : NEWLINE après simple_stmt nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        return line;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("\n");
        //res.append("line\n");
        res.append(this.simpleStmt.toString(indentation-1));
        return  res.toString();
    }
}
