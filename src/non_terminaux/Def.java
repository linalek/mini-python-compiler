package non_terminaux;

import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class Def {
    private Ident ident;
    private ArrayList<Ident> params;
    private Suite suite;

    public Def() {
        this.ident = null;
        this.params = new ArrayList<>();
        this.suite = null;
    }

    public void setIdent(Ident ident) {
        this.ident = ident;
    }

    public void setSuite(Suite suite) {
        this.suite = suite;
    }

    public void addParam(Ident ident) {
        this.params.add(ident);
    }

    public Ident getIdent() {
        return this.ident;
    }
    public ArrayList<Ident> getParams() {
        return this.params;
    }
    public Ident getParam(int i) {
        return this.params.get(i);
    }
    public Suite getSuite() {
        return this.suite;
    }

    public static Def read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
