package non_terminaux;

import compiler.SyntaxException;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class IdentWhat extends NonTerminal{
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
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        IdentWhat identWhat = new IdentWhat();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie s'il y a un ident
        if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
            identWhat.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
        } else {
            //on revient à comme avant chaque throw car on n'a pas réussi à lire l'affectation
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un identWhat impossible : ident nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un whatIdentIsIt
        try{
            identWhat.setWhatIdentIsIt(WhatIdentIsIt.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un whatIdentIsIt impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
        }

        return identWhat;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        //res.append("identWhat\n");
        res.append("\n");
        res.append(this.ident.toString(indentation+1));
        res.append(this.whatIdentIsIt.toString(indentation+1));
        return  res.toString();
    }
}
