package non_terminaux;

public class Suite implements AlternativeRule {
    private Line line;
    private Block block;

    public Suite() {
        this.line = null;
        this.block = null;
    }

    public Object findNotNull(){
        if (this.line != null) {
            return this.line;
        }
        if (this.block != null) {
            return this.block;
        }
        return null;
    }
}