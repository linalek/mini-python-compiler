package non_terminaux;

import compiler.SyntaxException;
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

    public static Block read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Block block = new Block();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le NEWLINE
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 20) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un block impossible : NEWLINE nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le BEGIN
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 21) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un block impossible : BEGIN après NEWLINE nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit les stmt
        while (!tokens.isEmpty()) {
            try {
                block.addStmt(Stmt.read(tokens));
            } catch (SyntaxException e) {
                break;
            }
        } if (block.stmts.isEmpty()) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un block impossible : au moins un stmt nécessaire après un BEGIN, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le END
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 22) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un block impossible : END après stmt nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        return block;
    }

    @Override
    public String toString(int indent) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indent));
        res.append("Block\n");
        for (Stmt stmt : stmts) {
            res.append(stmt.toString(indent+1));
        }
        return  res.toString();
    }
}
