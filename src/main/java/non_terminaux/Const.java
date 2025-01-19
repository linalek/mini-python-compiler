package non_terminaux;

import compiler.SyntaxException;
import terminaux.Integ;
import terminaux.Keyword;
import terminaux.Str;
import terminaux.Token;

import java.util.ArrayList;

public class Const extends NonTerminal implements AlternativeRule {
    private Integ integer;
    private Str string;
    private Keyword keywordTrue;
    private Keyword keywordFalse;
    private Keyword keywordNone;

    public Const() {
        this.integer = null;
        this.string = null;
        this.keywordTrue = null;
        this.keywordFalse = null;
        this.keywordNone = null;
    }

    public void setInteg(Integ integer) {
        this.integer = integer;
    }

    public void setStr(Str string) {
        this.string = string;
    }

    public void setKeywordTrue(Keyword keyword) {
        this.keywordTrue = keyword;
    }

    public void setKeywordFalse(Keyword keyword) {
        this.keywordFalse = keyword;
    }

    public void setKeywordNone(Keyword keyword) {
        this.keywordNone = keyword;
    }

    public Token findNotNull() {
        if (integer != null) {
            return integer;
        }
        if (string != null) {
            return string;
        }
        if (keywordTrue != null) {
            return keywordTrue;
        }
        if (keywordFalse != null) {
            return keywordFalse;
        }
        if (keywordNone != null) {
            return keywordNone;
        }
        return null;
    }

    public static Const read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);
        System.out.println(tokens.getFirst().getValue());
        Const constResult = new Const();
        if (!tokens.isEmpty()){
            if (tokens.getFirst() instanceof Integ){
                constResult.setInteg((Integ) tokens.removeFirst());
            } else if (tokens.getFirst() instanceof Str){
                constResult.setStr((Str) tokens.removeFirst());
            } else if (tokens.getFirst().getCode()==32){
                constResult.setKeywordTrue((Keyword) tokens.removeFirst());
            } else if (tokens.getFirst().getCode()==33){
                constResult.setKeywordFalse((Keyword) tokens.removeFirst());
            } else if (tokens.getFirst().getCode()==34){
                constResult.setKeywordNone((Keyword) tokens.removeFirst());
            }
            else {
                throw new SyntaxException("Impossible de lire une constante, à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            throw new SyntaxException("Impossible de lire une constante, à la ligne : "+ tokens.getFirst().getLine());
        }
        return constResult;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        //res.append("Const\n");
        res.append("\n");
        res.append(this.findNotNull().toString(indentation));
        return  res.toString();
    }
}

