package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class Stmt extends NonTerminal implements AlternativeRule {
    private Line line;
    private If ifItem;
    private  For forItem;

    public Stmt() {
        this.line = null;
        this.ifItem = null;
        this.forItem = null;
    }

    public void setLine(Line line) {
        this.line = line;
    }

    public void setIf(If ifItem){
        this.ifItem = ifItem;
    }

    public void setFor(For forItem){
        this.forItem = forItem;
    }

    public NonTerminal findNotNull(){
        if (this.line != null){
            return this.line;
        }
        if (this.ifItem != null){
            return this.ifItem;
        }
        if (this.forItem != null){
            return this.forItem;
        }
        return null;
    }

    public static Stmt read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);
        while (tokens.getFirst().getCode()==20){
            tokens.removeFirst();
        }

        if (tokens.getFirst().getCode() == 29){
            addError(new ErrorException("Les déclarations de fonctions doivent se faire en début de fichier", tokens.getFirst().getLine()));
            cutTokensToLine(tokens, tokens.getLast().getLine()+1);
            throw new NotThisRule("Pas de stmt");
        }

        Stmt stmt = new Stmt();
        try { //on essaye for
            stmt.setFor(For.read(tokens));
        } catch (NotThisRule e1) {
            try { //on essaye le if
                stmt.setIf(If.read(tokens));
            } catch (NotThisRule e2){
                try { // on essaye line
                    stmt.setLine(Line.read(tokens));
                } catch (NotThisRule e3) {
                    throw new NotThisRule("Pas de stmt");
                }
            }
        }
        return stmt;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("\n");
        //res.append("stmt\n");
        res.append(this.findNotNull().toString(indentation+1));
        return  res.toString();
    }

}
