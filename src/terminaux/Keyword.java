package terminaux;
public class Keyword extends Token {
    
    public Keyword(String value, int code) {
        super(value, code);
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }
    
}
