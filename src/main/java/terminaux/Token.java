package terminaux;
public abstract class Token {
    protected String value;
    protected int code;
    protected int line;

    public Token(String value, int code, int line) {
        this.value = value;
        this.code = code;
        this.line = line;
    }

    public String getValue() {
        return value;
    }

    public int getCode() {
        return code;
    }
    public int getLine() {
        return line;
    }

    public abstract String toString(int n);
}
