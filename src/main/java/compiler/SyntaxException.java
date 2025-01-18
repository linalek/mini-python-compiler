package compiler;

public class SyntaxException extends Exception {
    private int line;

    public SyntaxException(String message) {
        super(message);
        this.line = 0;
    }

    public SyntaxException(String message, int line) {
        super(message);
        this.line = line;
    }

    public int getLine() {
        return line;
    }
}