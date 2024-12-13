package terminaux;
public abstract class Token {
    protected String value;
    protected int code;

    public Token(String value, int code) {
        this.value = value;
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public int getCode() {
        return code;
    }

    public abstract String toString(int n);
}
