package terminaux;
public class Character extends Token {
    
    // Listes des caractères : ()[],=:
    public Character(String value, int code, int line){
        super(value, code, line);
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }

}
