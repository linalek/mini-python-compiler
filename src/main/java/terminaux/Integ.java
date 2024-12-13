package terminaux;
public class Integ extends Token {
    private int number;
    
    public Integ(String value, int code, int number, int line) {
        super(value, code, line);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }
}
