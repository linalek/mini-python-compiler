package non_terminaux;

import compiler.SyntaxException;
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

    public static Def read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Def def = new Def();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on vérifie le def
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 29) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un def impossible : def nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie s'il y a un ident
        if (!tokens.isEmpty() && tokens.getFirst() instanceof Ident){
            def.setIdent((Ident) tokens.getFirst());
            tokens.removeFirst();
        } else {
            //on revient à comme avant chaque throw car on n'a pas réussi à lire l'affectation
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un def impossible : ident nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie le (
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 44) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un def impossible : ( nécessaire, à la ligne : "+ tokens.getFirst().getLine());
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
                tokens = copyTokens;
                throw new SyntaxException("Erreur dans les paramètres du def, , à la ligne : "+ tokens.getFirst().getLine());
            }
            //implémentation de l'étoile dans la règle pour les paramètres
            while (!tokens.isEmpty()) {
                //on vérifie la ,
                System.out.println(def.params.size());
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
                    tokens = copyTokens; //on revient à comme avant
                    throw new SyntaxException("Lecture d'un def impossible : erreur dans les paramètres, à la ligne : "+ tokens.getFirst().getLine());
                }
            }
            //on vérifie la )
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 45){
                tokens.removeFirst();
            }else {
                tokens = copyTokens; //on revient à comme avant
                throw new SyntaxException("Lecture d'un def impossible : ) nécessaire, à la ligne : "+ tokens.getFirst().getLine());
            }
        }

        //on vérifie le :
        if (!tokens.isEmpty() && tokens.getFirst().getCode() == 49) {
            tokens.removeFirst();
        } else {
            tokens = copyTokens; //on revient à comme avant
            throw new SyntaxException("Lecture d'un def impossible : : nécessaire, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on vérifie s'il y a une suite
        if (!tokens.isEmpty()) {
            try {
                def.setSuite(Suite.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'une suite dans un def impossible :" + e.getMessage() + ", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un def impossible : suite nécessaire après un :, à la ligne : "+ tokens.getFirst().getLine());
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
        res.append("listParams\n");
        for (Ident param : params) {
            res.append(param.toString(indentation+2));
        }
        res.append(suite.toString(indentation+1));
        return  res.toString();
    }
}
