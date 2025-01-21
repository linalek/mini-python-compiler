package compiler;

import java.util.ArrayList;
import java.util.Arrays;

import terminaux.Binop;
import terminaux.Character;
import terminaux.Ident;
import terminaux.Integ;
import terminaux.Keyword;
import terminaux.Str;
import terminaux.Token;

public class Lexeur {
    private String text;
    private int length;
    private int position; //indice du caractère en cours de lecture
    private int line; //indice de la ligne en cours de lecture
    private ArrayList<Integer> listofindentation; // liste des longeurs d'indentations
    public ArrayList<Token> tokens; //ce qui nous interresse à la fin
    private String[] symbols_binop;
    private String[] symbols_characters;
    private ArrayList<String> listofkeywords;
    private int maxLengthIdentifier = 40;
    private ArrayList<ErrorException> errors;

    public Lexeur(String text) {
        this.text = text + "\n";
        position = 0;
        line = 1;
        length = this.text.length();
        listofindentation = new ArrayList<>();
        listofindentation.add(0);
        listofkeywords = new ArrayList<>();
        listofkeywords.addAll(Arrays.asList("NEWLINE", "BEGIN", "END", "if" , "then" , "else" , "for" , "in" , "return" , "def" , "and" , "or" , "True" , "False" , "None" , "print" , "not", "EOF"));
        tokens = new ArrayList<Token>();
        symbols_binop = new String[]{"+", "-", "*", "//", "%", "<=", ">=", "<", ">", "!=", "=="};
        symbols_characters = new String[]{"(", ")", "[", "]", ",", ":"}; //le = est lu avec les binop
        errors = new ArrayList<>();
    }

    public void addError(ErrorException e) {
        errors.add(e);
    }

    public ArrayList<ErrorException> getErrors() {
        return errors;
    }

    public void analyze() {
        while (this.position < this.length) {
            char currentChar = getChar();

            if (currentChar == '\r') {
                // Ignorer les retours chariot
                this.position++;
            }
            else if (currentChar == '\n') {
                line++;
                readNewLine();
            } 
            else if (currentChar == ' ') {
                this.position++; // on ignore les espaces
            }
            else if (isLetter(currentChar) || currentChar == '_') {
                readIdentifier();
            } 
            else if (isDigit(currentChar)) {
                readInteger();
            } 
            else if (currentChar == '#') {
                readComment();
                line++;
            }
            else if (currentChar == '"') {
                readString();
            }
            else if (canBeBinOp(currentChar)) {
                readBinop();
            } 
            else if (isSimpleChar(currentChar)){
                readSimpleCharacter();
            }
            else {
                addError(new ErrorException("Erreur lexicale, caractère non reconnu (" + currentChar +")", line));
                this.position++;
            }
        }
        readEndOfFile();
    }

    private boolean isLetter(char c) { // vérifie si le caractère est une lettre majuscule ou minuscule
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private boolean isDigit(char c) { // vérifie si le caractère est un chiffre
        return c >= '0' && c <= '9';
    }

    private boolean isSimpleChar(char c) { //vérifie si le caractère
        String s = "()[],:";
        return s.contains(String.valueOf(c));
    }

    public boolean canBeBinOp(char c) {//vérifie si le caractère est une opération binaire
        String s = "+-*/%<>!=";
        return s.contains(String.valueOf(c));
    }

    private int isThatAKeyword(String keyword){ // retourne 19 si ce n'est pas un keyword et le code du keyword si s'en est un
        return listofkeywords.indexOf(keyword)+20; 
    }

    private int getOpCode(String operator) {
        int index = Arrays.asList(symbols_binop).indexOf(operator);
        return index != -1 ? index + 1 : -1;
    }

    private int getCharCode(char character) {
        int index = Arrays.asList(symbols_characters).indexOf(String.valueOf(character));
        return index != -1 ? index + 44 : -1;
    }

    private char getChar(){ //donne le caractère en cours de lecture
        return this.text.charAt(this.position);
    }


    private void readNewLine() { // gère l'indentation et ajoute les tokens NEWLINE BEGIN et END
        this.tokens.add(new Keyword("NEWLINE", 20, line)); // si on rencontre un retour à la ligne on ajoute un token NEWLINE
        this.position++;    
        int i = 0;
        while (this.position < this.length && (getChar() == ' ' || getChar() == '\n')) {
            if (getChar() == '\n') {
                this.position++;
                i=0;
                line++;
            }
            else {
                i++;
                this.position++;
            }
        }

        if (i > this.listofindentation.getLast()) { // si l'indentation est plus grande que la précédente on ajoute un BEGIN
            this.listofindentation.add(i);
            this.tokens.add(new Keyword("BEGIN", 21, line));
        } else if (i < this.listofindentation.getLast()) { // si l'indentation est plus petite que la précédente on ajoute un END
            while (i < this.listofindentation.getLast()) {
                this.listofindentation.removeLast();
                this.tokens.add(new Keyword("END", 22, line));
            }
        }

    }

    private void readComment(){  //gère la lecture des commentaires
        this.position++;
        while (this.position < this.length && getChar() != '\n') {
            this.position++;
        }
        this.position++;
        this.tokens.add(new Keyword("NEWLINE", 20, line)); // si on rencontre un retour à la ligne on ajoute un token NEWLINE
    }

    private void readInteger() { // gère la lecture des entiers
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
            addError(new ErrorException("Erreur lexicale, caractère après un entier impossible (" + this.text.charAt(this.position-1) + getChar() + ")", line));
            this.position++;
        }

        this.tokens.add(new Integ(value, 42, Integer.parseInt(value), line));
    }

    private void readString() { // gère la lecture des strings
        String value = "";
        this.position ++;

        while (this.position < this.length && getChar() != '"'){
                value += getChar();
                this.position++;
        }

        if (this.position >= this.length) {
            addError(new ErrorException("Erreur lexicale, chaîne de caractères non terminée", line));
        }

        this.position++;
        this.tokens.add(new Str(value,43, line));
    }

    private void readBinop() {
        String binop = String.valueOf(getChar()); 
        this.position++;
    
        // On regarde s'il y a un second caractère
        if (this.position < this.length) {
            char nextChar = getChar();
            String possibleTwoCharOp = binop + nextChar;
            for (String op: symbols_binop){
                if (possibleTwoCharOp.equals(op)){
                    binop = possibleTwoCharOp;
                    this.position++;
                }
            }
        }
        
        int code = getOpCode(binop);
        if (code != -1) {
            tokens.add(new Binop(binop, code, line));
        } else {
            if (binop.equals("=")){
                tokens.add(new Character("=",50, line));
            }
            else {
                addError(new ErrorException("Erreur lexicale, opérateur non reconnu (" + binop + ')', line));
                this.position++;
            }
        }
    }

    private void readIdentifier() {
        int i = 0;
        String value = "";
        String nextPossible = "+-*/%<>!= \n([]),:";
        while (this.position < this.length && !(nextPossible.contains(String.valueOf(getChar()))) && (isLetter(getChar()) || isDigit(getChar()) || getChar()=='_') && i<maxLengthIdentifier){
            value += getChar();
            this.position++;
            i++;
        }
        if (i>=maxLengthIdentifier){
            while (this.position < this.length && (!(nextPossible.contains(String.valueOf(getChar()))))) {
                this.position++;
            }
            addError(new ErrorException("Erreur lexicale, identificateur trop long (" + value + ")", line));

        }
        int code=isThatAKeyword(value);

        
        if (code==30 || code==31) { //or ou and
            tokens.add(new Binop(value, code, line));
        }
        else if (code>=20) { //si c'est un keyword
            tokens.add(new Keyword(value, code, line));
        }
        else {
            tokens.add(new Ident(value,41, line));
        }

    }

    private void readSimpleCharacter(){
        char character = getChar();
        int code = getCharCode(character);
        tokens.add(new Character(String.valueOf(character), code, line));
        this.position++;
    }

    private void readEndOfFile(){
        for (int i = 0; i < listofindentation.size()-1;i++){ //si il reste des begin non fermé
            tokens.add(new Keyword("END", 22, line));
        } 
        if (!(tokens.getLast().getCode()==20)){
            tokens.add(new Keyword("NEWLINE", 20, line+1));
        }
        tokens.add(new Keyword("EOF", 37, line+1));  //on finit par EOF
    }
}