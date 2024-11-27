package terminaux;
public class Ident extends Token {
    private static int number = 0;
    
    public Ident(String value, int code) {
        super(value, code);
        number++;
    }
    
    public static int getNumber() {
        return number;
    }
    
}
