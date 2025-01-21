package non_terminaux;

import compiler.SyntaxException;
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

    public static MulExpr read(ArrayList<Token> tokens) throws SyntaxException {
        MulExpr mulExpr = new MulExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                mulExpr.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un UnaryExpr dans un mulExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un mulExpr impossible : unaryExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un mulExprBis
        if (!tokens.isEmpty()) {
            try {
                mulExpr.setMulExprBis(MulExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un mulExprBis dans un mulExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un mulExpr impossible : mulExprBis nécessaire après un unaryExpr, à la ligne : "+ tokens.getFirst().getLine());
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
