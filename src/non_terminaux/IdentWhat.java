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
        IdentWhat identWhat = new IdentWhat();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie s'il y a un ident
        if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
            identWhat.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
        } else {
            //on revient à comme avant chaque throw car on n'a pas réussi à lire l'affectation
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un identWhat impossible : ident nécessaire");
        }
        //on lit un whatIdentIsIt
        if (!tokens.isEmpty()) {
            try {
                identWhat.setWhatIdentIsIt(WhatIdentIsIt.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un whatIdentIsIt dans un identWhat impossible :" + e.getMessage());
            }
        } else { //WhatIdentIsIt peut être un exprBis qui lui même peut être le mot vide
            ExprBis exprBis = new ExprBis();
            WhatIdentIsIt whatIdentIsIt = new WhatIdentIsIt();
            whatIdentIsIt.setExprBis(exprBis);
            identWhat.setWhatIdentIsIt(whatIdentIsIt);
        }
        return identWhat;
    }
}
