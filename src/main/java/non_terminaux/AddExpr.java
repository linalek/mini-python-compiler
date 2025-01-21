package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class AddExpr extends NonTerminal {
    private MulExpr mulExpr;
    private AddExprBis addExprBis;

    public AddExpr() {
        mulExpr=null;
        addExprBis=null;

    }

    public void setMulExpr(MulExpr mulExpr) {
        this.mulExpr = mulExpr;
    }

    public MulExpr getMulExpr() {
        return mulExpr;
    }

    public void setAddExprBis(AddExprBis addExprBis) {
        this.addExprBis = addExprBis;
    }

    public AddExprBis getAddExprBis() {
        return addExprBis;
    }

    public static AddExpr read(ArrayList<Token> tokens) throws NotThisRule {
        AddExpr addExpr = new AddExpr();

        int sizeErrors = getErrors().size();

        //on lit un mulExpr
        if (!tokens.isEmpty()) {
            try {
                addExpr.setMulExpr(MulExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de AddExpr");
            }
        } else {
            throw new NotThisRule("Pas de AddExpr");
        }

        //on lit un addExprBis qui si mulExpr sans erreur
        if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
            addExpr.setAddExprBis(AddExprBis.read(tokens));
        }

        return addExpr;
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
        return res.toString();
    }
}
