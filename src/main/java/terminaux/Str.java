package terminaux;
public class Str extends Token{
    public Str(String value, int code, int line) {
        super(value, code, line);
    }

    public String toString(int n){
        return "\t".repeat(n) + "\"" +this.value + "\"\n";
    }
}
