import java.util.ArrayList;
import java.util.Arrays;

public class Lexeur {
    private String text;
    private int length;
    private int position;
    private ArrayList<Integer> listofindentation; // liste des longeurs d'indentations
    public ArrayList<Token> tokens;
    private String[] Op;
    private ArrayList<String> listofkeywords;

    public Lexeur(String text) {
        this.text = text;
        position = 0;
        length = text.length();
        listofindentation = new ArrayList<>();
        listofindentation.add(0);
        listofkeywords = new ArrayList<>();
        listofkeywords.addAll(Arrays.asList("NEWLINE", "BEGIN", "END" , "if" , "then" , "else" , "for" , "in" , "return" , "def" , "and" , "or" , "True" , "False" , "None" , "print" , "not"));
        tokens = new ArrayList<Token>();
        Op = new String[]{"+", "*", "-", "//", "%", "<=", ">=", "<", ">", "!=", "=="};
    }

    public void analyze() throws LexicalException {
        while (this.position < this.length) {
            if (getChar() == '\n') {
                readNewLine();
            } 
            else if (getChar() == ' ') {
                this.position++; // on ignore les espaces
            }
            else if (isLetter(getChar()) || getChar() == '_') {
                readIdentifier();
            } 
            else if (isDigit(getChar())) {
                readInteger();
            } 
            else if (getChar() == '#') {
                readComment();
            }
            else if (getChar() == '"') {
                readString();
            }
            else if (isBinOp(String.valueOf(getChar()))) {
                readBinop();
            }
            else{
                this.position++;
            }
        }
    }

    private boolean isLetter(char c) { // vérifie si le caractère est une lettre majuscule ou minuscule
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private boolean isDigit(char c) { // vérifie si le caractère est un chiffre
        return c >= '0' && c <= '9';
    }

    private char getChar(){ //donne le caractère en cours de lecture
        return this.text.charAt(this.position);
    }

    private void readNewLine() { // gère l'indentation et ajoute les tokens NEWLINE BEGIN et END
        this.tokens.add(new Keyword("NEWLINE", 20)); // si on rencontre un retour à la ligne on ajoute un token NEWLINE
        this.position++;    
        int i = 0;
        while (getChar() == ' ') {
            i++;
            this.position++;
        }
        if (i > this.listofindentation.getLast()) { // si l'indentation est plus grande que la précédente on ajoute un BEGIN
            this.listofindentation.add(i);
            this.tokens.add(new Keyword("BEGIN", 21));
        } else if (i < this.listofindentation.getLast()) { // si l'indentation est plus petite que la précédente on ajoute un END
            while (i < this.listofindentation.getLast()) {
                this.listofindentation.removeLast();
                this.tokens.add(new Keyword("END", 22));
            }
        }

    }

    private void readComment(){  //gère la lecture des commentaires
        this.position ++;

        while (getChar() != '\n'){
            this.position++;
        }
    }

    private void readInteger() throws LexicalException { // gère la lecture des entiers
        String value = String.valueOf(getChar());
        this.position ++;

        if (Integer.parseInt(value) != 0){
            while (isDigit(getChar())){
                value += getChar();
                this.position++;
            }
        }

        //ne peuvent suivre un entier que les caractères : "+-*/%<>!= \n([]),:"
        String nextPossible = "+-*/%<>!= \n([]),:";
        if (!(nextPossible.contains(String.valueOf(getChar())))){
            throw new LexicalException("caractère après entier impossible : " + this.text.charAt(this.position-1) + getChar());
        }

        this.tokens.add(new Integ(value, 42, Integer.parseInt(value)));
    }

    private void readString() throws LexicalException { // gère la lecture des strings
        String value = "";
        this.position ++;

        while (this.position < this.length && getChar() != '"'){
                value += getChar();
                this.position++;
        }

        if (this.position >= this.length) {
            throw new LexicalException("Chaîne de caractères non terminée");
        }

        this.position++;
        this.tokens.add(new Str(value,43));
    }

    private void readBinop() throws LexicalException {
        String binop = String.valueOf(getChar()); 
        this.position++;
    
        // On regarde s'il y a un second caractère
        if (this.position < this.length) {
            char nextChar = getChar();
            String possibleTwoCharOp = binop + nextChar;

            if (isBinOp(possibleTwoCharOp)) {
                binop = possibleTwoCharOp; 
                this.position++;  
            }
        }
        
        Integer code = getOpCode(binop);
        if (code != null) {
            tokens.add(new Binop(binop, code)); 
        } else {
            throw new LexicalException("Opérateur non reconnu : " + binop);
        }
    }

    public boolean isBinOp(String s) {
        for (String op : Op) {
            if (op.equals(s)) {
                return true;
            }
        }
        return false;
    }

    private int isThatAKeyword(String keyword){
        return listofkeywords.indexOf(keyword)+20; // retourne 19 si ce n'est pas un keyword et le code du keyword si s'en est un
    }

    private void readIdentifier() {
        String value = "";
        String nextPossible = "+-*/%<>!= \n([]),:";
        while (this.position < this.length && !(nextPossible.contains(String.valueOf(getChar())))){
            value += getChar();
            this.position++;
        }
        int code=isThatAKeyword(value);

        
        if (code==30 || code==31) {
            tokens.add(new Binop(value, code));
        }
        else if (code>=20) {
            tokens.add(new Keyword(value, code));
        }
        else {
            tokens.add(new Ident(value,41));
        }

    }

    int getOpCode(String operator) {
        int index = Arrays.asList(Op).indexOf(operator);
        return index != -1 ? index + 1 : -1;
    }
}