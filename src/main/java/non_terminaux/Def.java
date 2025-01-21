package non_terminaux;

import compiler.NotThisRule;
import compiler.ErrorException;
import terminaux.Ident;
import terminaux.Token;

import java.util.ArrayList;

public class Def extends NonTerminal{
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

    public static Def read(ArrayList<Token> tokens) throws NotThisRule {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Def def = new Def();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        int line = tokens.getFirst().getLine();

        //on vérifie le def
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 29) {
            tokens.removeFirst();
        } else {
            throw new NotThisRule("Pas de Def");
        }
        //on est dans un def, on essaye de lire la déclaration
        try{
            //on vérifie s'il y a un ident
            if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
                def.setIdent((Ident) tokens.getFirst());
                tokens.removeFirst();
            } else {
                throw new ErrorException("Erreur dans le nom de la fonction", line);
            }

            //on vérifie le (
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Paramètre(s) manquant(s) après le nom de la fonction", line);
            }
            //on teste s'il y a une )
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45){
                tokens.removeFirst();
            }
            else {
                //on vérifie le premier Ident
                if (tokens.getFirst() instanceof Ident){
                    def.addParam((Ident) tokens.getFirst());
                    tokens.removeFirst();
                }
                else{
                    throw new ErrorException("Erreur dans les paramètres de la fonction", line);
                }
                //implémentation de l'étoile dans la règle pour les paramètres
                while (!tokens.isEmpty()) {
                    //on vérifie la ,
                    if (tokens.getFirst().getCode() == 48 && !def.params.isEmpty()) {
                        tokens.removeFirst();
                    }
                    else{
                        break;
                    }
                    //on vérifie s'il y a un ident
                    if (tokens.getFirst() instanceof Ident) {
                        def.addParam((Ident) tokens.getFirst());
                        tokens.removeFirst();
                    }
                    else {
                        throw new ErrorException("Erreur dans les paramètres de la fonction", line);
                    }
                }
                //on vérifie la )
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45){
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Paranthèse fermante nécessaire après les paramètres de la fonction", line);
                }
            }

            //on vérifie le :
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
                tokens.removeFirst();
            } else {
                throw new ErrorException("Deux points nécessaires après la déclaration d'une fonction", line);
            }
        } catch (ErrorException e) {
            addError(e);
            //on saute les tokens jusqu'à la prochaine ligne
            cutTokensToLine(tokens, line);

        }

        //on vérifie s'il y a une suite
        if (!tokens.isEmpty()) {
            try {
                def.setSuite(Suite.read(tokens));
            } catch (NotThisRule e) {
                addError(new ErrorException("Définition de la fonction vide", line));
            }
        } else {
            addError(new ErrorException("Définition de la fonction vide", line));
        }

        return def;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("function\n");
        res.append("\t".repeat(indentation+1));
        res.append("name\n");
        res.append(ident.toString(indentation+2));
        res.append("\t".repeat(indentation+1));
        res.append("functionParams\n");
        for (Ident param : params) {
            res.append(param.toString(indentation+2));
        }
        res.append(suite.toString(indentation+1));
        return  res.toString();
    }
}
