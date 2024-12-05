package non_terminaux;

import java.util.ArrayList;

import terminaux.Keyword;
import terminaux.Token;

public class File  {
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

    public ArrayList<Def> getDefs(){
        return defs;
    }
    public Def getDef(int i){
        return defs.get(i);
    }
    public ArrayList<Stmt> getStmts(){
        return stmts;
    }
    public Stmt getStmt(int i){
        return stmts.get(i);
    }

    public static File read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
