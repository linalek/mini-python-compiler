package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class Block {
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
        return null;
    }
}
