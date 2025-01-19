package non_terminaux;

import compiler.SyntaxException;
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
    public static MulExprBis read(ArrayList<Token> tokens) throws SyntaxException {
        MulExprBis mulExprBis = new MulExprBis();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);



        //on vérifie le * , // ou %
        if (!tokens.isEmpty() && (tokens.getFirst().getCode() >=3 || tokens.getFirst().getCode() <=5)) {
            mulExprBis.setBinop((Binop) tokens.getFirst());
            tokens.removeFirst();
        } else {
            return new MulExprBis();
        }

        //on lit un unaryExpr
        if (!tokens.isEmpty()) {
            try {
                mulExprBis.setUnaryExpr(UnaryExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un unaryExpr dans un mulExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un mulExprBis impossible : unaryExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }

        //on lit un mulExprBis
        if (!tokens.isEmpty()) {
            try {
                mulExprBis.setMulExprBis(MulExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un mulExprBis dans un mulExprBis impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un mulExprBis impossible : mulExprBis nécessaire après un mulExpr, à la ligne : "+ tokens.getFirst().getLine());
        }
        return mulExprBis;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append(unaryExpr.toString(indentation));
        if (!mulExprBis.isItEmpty()) {
            res.append(mulExprBis.toString(indentation));
        }
        return  res.toString();
    }
}
