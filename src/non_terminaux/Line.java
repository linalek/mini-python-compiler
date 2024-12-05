package non_terminaux;

import terminaux.Keyword;
import terminaux.Token;

import java.util.ArrayList;

public class Line  {
    private SimpleStmt simpleStmt;

    public Line(){
        this.simpleStmt = null;
    }

    public void setSimpleStmt(SimpleStmt simpleStmt) {
        this.simpleStmt = simpleStmt;
    }
    public SimpleStmt getSimpleStmt() {
        return simpleStmt;
    }

    public static Line read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
