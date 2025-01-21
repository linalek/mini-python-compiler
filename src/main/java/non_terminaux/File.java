package non_terminaux;

import java.util.ArrayList;

import compiler.NotThisRule;
import compiler.ErrorException;
import terminaux.Token;

public class File extends NonTerminal{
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

    public static File read(ArrayList<Token> tokens) throws ErrorException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);
        File file = new File();

        //on vérifie le NEWLINE si il y en a un ou non
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 20) {
            tokens.removeFirst();
        }

        //on lit les def si il y en a
        while(!tokens.isEmpty()){
            try {
                Def def = Def.read(tokens);
                file.addDef(def);
            } catch (NotThisRule e) {
                break;
            }
        }
        int line =  tokens.getFirst().getLine();
        //on lit des stmt si il y a
        while(!tokens.isEmpty()){
            try {
                file.addStmt(Stmt.read(tokens));
            } catch (NotThisRule e) {
                if (tokens.size() > 1 && !tokens.isEmpty()) {
                    addError(new ErrorException("Instruction non reconnue", tokens.getFirst().getLine()));
                }
                break;
            }
        }
        if (file.stmts.isEmpty()) {
            addError(new ErrorException("Au moins une instruction nécessaire dans le fichier", line));
        } // on doit au moins avoir 1 stmt

        //on vérifie le EOF
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 37) {
            tokens.removeFirst();
        }

        return file;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("file\n");
        //fait un noeud liste de fonctions si on a au moins une fonction déinie
        if (!defs.isEmpty()) {
            res.append("\t".repeat(indentation+1));
            res.append("listFunctions\n");
            for (Def def : defs) {
                res.append(def.toString(indentation+2));
            }
        }
        //fait un noeud liste de stmts si on a au moins un stmt
        if (!stmts.isEmpty()) {
            res.append("\t".repeat(indentation+1));
            res.append("listStmts\n");
            for (Stmt stmt : stmts) {
                res.append(stmt.toString(indentation+2));
            }
        }
        return  res.toString();
    }
}
