package compiler;

public class ErrorException extends Exception {
    private final int line;

    public ErrorException(String message) {
        super(message);
        this.line = 0;
    }

    public ErrorException(String message, int line) {
        super(message);
        this.line = line;
    }

    public int getLine() {
        return line;
    }
}