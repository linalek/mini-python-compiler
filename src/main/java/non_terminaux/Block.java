package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
import terminaux.Token;

import java.util.ArrayList;

public class Block extends NonTerminal{
    private ArrayList<Stmt> stmts;

    public Block() {
        this.stmts = new ArrayList<>();
    }

    public void addStmt(Stmt stmt) {
        this.stmts.add(stmt);
    }

    public ArrayList<Stmt> getStmts() {
        return stmts;
    }
    public Stmt getStmt(int index) {
        return stmts.get(index);
    }

    public static Block read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Block block = new Block();

        int line = tokens.getFirst().getLine();

        //on vérifie le NEWLINE
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 20) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de block");
        }

        // on est sûr qu'on est dans un bloc
        try {
            //on vérifie le BEGIN
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 21) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Block d'instruction vide ou indexation manquante", line);
            }

            //on lit les stmt
            while (!tokens.isEmpty()) {
                try {
                    block.addStmt(Stmt.read(tokens));
                } catch (NotThisRule e) {
                    break;
                }
            } if (block.stmts.isEmpty()) {
                throw new ErrorException("Block d'instruction vide", line);
            }

            //on vérifie le END
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 22) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Lecture d'un block impossible : END après stmt nécessaire", line);
            }
        } catch (ErrorException e) {
            addError(e);
        }


        return block;
    }

    @Override
    public String toString(int indent) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indent));
        res.append("block\n");
        for (Stmt stmt : stmts) {
            res.append(stmt.toString(indent+1));
        }
        return  res.toString();
    }
}
