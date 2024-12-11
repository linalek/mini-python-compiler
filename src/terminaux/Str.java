package terminaux;
public class Str extends Token{
    public Str(String value, int code) {
        super(value, code);
    }

    public String toString(int n){
        return "\t".repeat(n) + "\"" +this.value + "\"\n";
    }
}
