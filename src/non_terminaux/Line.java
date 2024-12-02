package non_terminaux;

import terminaux.Keyword;

public class Line {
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
}
