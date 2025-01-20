package non_terminaux;

import compiler.SyntaxException;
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

    public static Stmt read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Stmt stmt = new Stmt();
        try {
            stmt.setLine(Line.read(tokens));
        } catch (SyntaxException s1) {
            try {
                stmt.setIf(If.read(tokens));
            } catch (SyntaxException s2){
                try {
                    stmt.setFor(For.read(tokens));
                } catch (SyntaxException s3) {
                    throw new SyntaxException("Lecture de Stmt impossible, à la ligne : "+ tokens.getFirst().getLine());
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
