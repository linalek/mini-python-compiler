package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class ConstExpr extends NonTerminal{
    private Const constItem;
    private ExprBis exprBis;

    public ConstExpr() {
        this.constItem = null;
        this.exprBis = null;
    }

    public void setConstConst(Const constItem) {
        this.constItem = constItem;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public Const getConstConst() {
        return this.constItem;
    }
    public ExprBis getExprBis() {
        return exprBis;
    }

    public static ConstExpr read(ArrayList<Token> tokens) throws SyntaxException {
        ConstExpr constExpr = new ConstExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens); //s'il faut revenir en arrière

        //on lit un const
        if (!tokens.isEmpty()) {
            try {
                constExpr.setConstConst(Const.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un const dans un constExpr impossible :" + e.getMessage());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une line impossible : simple_stmt nécessaire");
        }
        //on lit un exprBis
        try{
            constExpr.setExprBis(ExprBis.read(tokens));
        } catch (SyntaxException e) {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'une exprBis dans un constExpr impossible :" + e.getMessage());
        }



        return constExpr;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("constExpr\n");
        res.append(constItem.toString(indentation+1));
        res.append("\n");
        res.append(exprBis.toString(indentation+1));
        res.append("\n");
        return  res.toString();
    }
}
