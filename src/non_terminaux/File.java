package non_terminaux;

import java.util.ArrayList;

import terminaux.Keyword;

public class File {
    private ArrayList<Def> defs;
    private ArrayList<Stmt> stmts;

    public File(){
        defs = new ArrayList<Def>();
        stmts = new ArrayList<Stmt>();
    }

    public void addDef(Def def){
        defs.add(def);
    }

    public void addStmt(Stmt stmt){
        stmts.add(stmt);
    }
}
