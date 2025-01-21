package non_terminaux;

import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class MulExpr extends NonTerminal {
    private UnaryExpr unaryExpr;
    private MulExprBis mulExprBis;

    public MulExpr() {
        unaryExpr = null;
        mulExprBis = null;

    }

    public UnaryExpr getUnaryExpr() {
        return unaryExpr;
    }

    public void setUnaryExpr(UnaryExpr unaryExpr) {
        this.unaryExpr = unaryExpr;
    }

    public MulExprBis getMulExprBis() {
        return mulExprBis;
    }

    public void setMulExprBis(MulExprBis mulExprBis) {
        this.mulExprBis = mulExprBis;
    }

    public static MulExpr read(ArrayList<Token> tokens) throws NotThisRule {
        MulExpr mulExpr = new MulExpr();

        int sizeErrors = getErrors().size();

        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                mulExpr.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (NotThisRule e) {
                throw new NotThisRule("Pas de MulExpr");
            }
        } else {
            throw new NotThisRule("Pas de MulExpr");
        }

        //on lit un mulExprBis si pas d'erreur avant
        if (!tokens.isEmpty() && sizeErrors==getErrors().size()) {
            mulExpr.setMulExprBis(MulExprBis.read(tokens));
        }

        return mulExpr;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        if (mulExprBis.isItEmpty()) {
            res.append(unaryExpr.toString(indentation));
        }
        else {
            res.append("\t".repeat(indentation));
            res.append(mulExprBis.getBinop().getValue()+"\n");
            res.append(unaryExpr.toString(indentation+1));
            res.append(mulExprBis.toString(indentation+1));
        }
        return res.toString();
    }
}
