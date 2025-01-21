package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Binop;
import terminaux.Token;

import java.util.ArrayList;

public class MulExprBis extends NonTerminal implements CanBeEmpty{
    private UnaryExpr unaryExpr;
    private Binop binop;
    private MulExprBis mulExprBis;

    public MulExprBis() {
        unaryExpr = null;
        binop = null;
        mulExprBis = null;

    }

    @Override
    public Boolean isItEmpty() {
        return unaryExpr == null && binop == null;
    }

    public UnaryExpr getUnaryExpr() {
        return unaryExpr;
    }

    public void setUnaryExpr(UnaryExpr unaryExpr) {
        this.unaryExpr = unaryExpr;
    }

    public Binop getBinop() {
        return binop;
    }

    public void setBinop(Binop binop) {
        this.binop = binop;
    }

    public MulExprBis getMulExprBis() {
        return mulExprBis;
    }

    public void setMulExprBis(MulExprBis mulExprBis) {
        this.mulExprBis = mulExprBis;
    }
    public static MulExprBis read(ArrayList<Token> tokens) {
        MulExprBis mulExprBis = new MulExprBis();

        int line = tokens.getFirst().getLine();

        //on vérifie le * , // ou %
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() >=3 && tokens.getFirst().getCode() <=5)) {
            mulExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new MulExprBis();
        }

        try{
            //on lit un unaryExpr
            int sizeErrors = getErrors().size();
            if (!tokens.isEmpty()) {
                try {
                    mulExprBis.setUnaryExpr(UnaryExpr.read(tokens));
                } catch (NotThisRule e) {
                    throw new ErrorException("Expression incorrecte après l'opérateur " + mulExprBis.getBinop().getValue(), line);
                }
            } else {
                throw new ErrorException("Expression incorrecte après l'opérateur " + mulExprBis.getBinop().getValue(), line);
            }

            //on lit un mulExprBis que s'il n'y a pas d'erreur
            if (!tokens.isEmpty() && getErrors().size() == sizeErrors) {
                mulExprBis.setMulExprBis(MulExprBis.read(tokens));
            }
        } catch (ErrorException error){
            addError(error);
            cutTokensToLine(tokens, line);
        }

        return mulExprBis;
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
        return  res.toString();
    }
}
