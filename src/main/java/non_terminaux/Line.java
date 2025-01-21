package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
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

    public static Line read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        int lineNumber = tokens.getFirst().getLine();

        Line line = new Line();

        int sizeErrors = getErrors().size();

        //on lit un simple_stmt
        if (!tokens.isEmpty()) {
            try {
                line.setSimpleStmt(SimpleStmt.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de Line");
            }
        } else {
            throw new NotThisRule("Pas de Line");
        }

        if (sizeErrors == getErrors().size()) {
            //on vérifie le NEWLINE
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 20) {
                tokens.removeFirst();
            } else if (!tokens.isEmpty() && tokens.getFirst().getLine() == lineNumber) {
                addError(new ErrorException("Instruction non reconnue", lineNumber));
                cutTokensToLine(tokens, lineNumber);
            }
            else {
                addError(new ErrorException("Retour à la ligne manquant", lineNumber));
                cutTokensToLine(tokens, lineNumber);
            }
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
