package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class Stmt implements AlternativeRule {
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

    public Object findNotNull(){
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
        return null;
    }


}
