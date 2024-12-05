package non_terminaux;

import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class IdentWhat {
    private Ident ident;
    private WhatIdentIsIt whatIdentIsIt;

    public IdentWhat() {
        this.ident = null;
        this.whatIdentIsIt = null;
    }

    public void setIdent(Ident ident) {
        this.ident = ident;
    }

    public void setWhatIdentIsIt(WhatIdentIsIt whatIdentIsIt) {
        this.whatIdentIsIt = whatIdentIsIt;
    }
    public Ident getIdent() {
        return ident;
    }
    public WhatIdentIsIt getWhatIdentIsIt() {
        return whatIdentIsIt;
    }

    public static IdentWhat read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
