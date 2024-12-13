package terminaux;
public class Binop extends Token{
    
    public Binop(String value, int code, int line) {
        super(value, code, line);
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }
}
