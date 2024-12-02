package non_terminaux;

import terminaux.Ident;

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
}
