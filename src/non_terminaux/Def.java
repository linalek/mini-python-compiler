package non_terminaux;

import terminaux.Ident;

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
}
