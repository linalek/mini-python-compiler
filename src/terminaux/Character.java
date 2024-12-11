package terminaux;
public class Character extends Token {
    
    // Listes des caractères : ()[],=:
    public Character(String value, int code){
        super(value, code);
    }

    public String toString(int n){
        return "\t".repeat(n) + this.value + "\n";
    }

}
