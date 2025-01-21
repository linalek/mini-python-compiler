package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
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

    public static AddExprBis read(ArrayList<Token> tokens) {
        AddExprBis addExprBis = new AddExprBis();

        int line = tokens.getFirst().getLine();

        //on vérifie le + ou -
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() == 1 || tokens.getFirst().getCode() == 2)) {
            addExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new AddExprBis();
        }

        //on continue car on sait que l'on est dans un addExprBis
        try{
            //on lit un mulExpr
            int sizeErrors = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    addExprBis.setMulExpr(MulExpr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après un "+ addExprBis.getBinop().getValue(), line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après un "+ addExprBis.getBinop().getValue(), line);
            }

            //on lit un addExprBis que si pas d'erreur avant
            if (!tokens.isEmpty() && getErrors().size()==sizeErrors) {
                addExprBis.setAddExprBis(AddExprBis.read(tokens));
            }
        } catch (ErrorException e){
            addError(e);
            cutTokensToLine(tokens, line);
        }

        return addExprBis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (addExprBis.isItEmpty()) {
            res.append(mulExpr.toString(indentation));
        }
        else {
            res.append("\t".repeat(indentation));
            res.append(addExprBis.getBinop().getValue()+"\n");
            res.append(mulExpr.toString(indentation+1));
            res.append(addExprBis.toString(indentation+1));
        }
        return  res.toString();
    }
}
