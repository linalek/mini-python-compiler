package terminaux;
public class Binop extends Token{
    
    public Binop(String value, int code) {
        super(value, code);
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }
}
