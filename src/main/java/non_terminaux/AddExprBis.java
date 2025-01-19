package non_terminaux;

import compiler.SyntaxException;
import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class AddExprBis extends NonTerminal implements CanBeEmpty {
    private Binop binop;
    private MulExpr mulExpr;
    private AddExprBis addExprBis;

    public AddExprBis() {
        binop=null;
        mulExpr=null;
        addExprBis=null;
    }

    public Binop getBinop() {
        return binop;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }

    public MulExpr getMulExpr() {
        return mulExpr;
    }

    public void setMulExpr(MulExpr mulExpr) {
        this.mulExpr = mulExpr;
    }

    public AddExprBis getAddExprBis() {
        return addExprBis;
    }
    public void setAddExprBis(AddExprBis addExprBis) {
        this.addExprBis = addExprBis;
    }

    @Override
    public Boolean isItEmpty() {
        return binop==null || mulExpr==null || addExprBis==null;
    }

    public static AddExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        AddExprBis addExprBis = new AddExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on vérifie le + ou -
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() == 1 || tokens.getFirst().getCode() == 2)) {
            addExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new AddExprBis();
        }

        //on lit un mulExpr
        if (!tokens.isEmpty()) {
            try {
                addExprBis.setMulExpr(MulExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un MulExpr dans un addExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un addExprBis impossible : MulExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un addExprBis
        if (!tokens.isEmpty()) {
            try {
                addExprBis.setAddExprBis(AddExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un addExprBis dans un addExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un addExprBis impossible : addExprBis nécessaire après un mulExpr, à la ligne : "+ tokens.getFirst().getLine());
        }
        return addExprBis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(mulExpr.toString(indentation));
        if (!addExprBis.isItEmpty()) {
            res.append(addExprBis.toString(indentation));
        }
        return  res.toString();
    }
}
