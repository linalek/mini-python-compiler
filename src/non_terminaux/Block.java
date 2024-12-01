package non_terminaux;

import java.util.ArrayList;

public class Block {
    private ArrayList<Stmt> stmts;

    public Block() {
        this.stmts = new ArrayList<>();
    }

    public void addStmt(Stmt stmt) {
        this.stmts.add(stmt);
    }
}
