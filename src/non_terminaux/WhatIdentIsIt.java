package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class WhatIdentIsIt extends NonTerminal implements AlternativeRule{
    private ExprBis exprBis;
    private ExprParenthesis exprParenthesis;

    public WhatIdentIsIt() {
        this.exprBis = null;
        this.exprParenthesis = null;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public void setExprParenthesis(ExprParenthesis exprParenthesis) {
        this.exprParenthesis = exprParenthesis;
    }

    public NonTerminal findNotNull() {
        if (exprBis != null) {
            return exprBis;
        }
        if (exprParenthesis != null) {
            return exprParenthesis;
        }
        return null;
    }

    public static WhatIdentIsIt read(ArrayList<Token> tokens) throws SyntaxException {
        WhatIdentIsIt whatIdentIsIt = new WhatIdentIsIt();
        try {
            whatIdentIsIt.setExprParenthesis(ExprParenthesis.read(tokens));
        } catch (SyntaxException s1) {
            try {
                whatIdentIsIt.setExprBis(ExprBis.read(tokens));
            } catch (SyntaxException s2){
                throw new SyntaxException("Lecture de WhatIdentIsIt impossible");
            }
        }
        return whatIdentIsIt;
    }
    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("WhatIdentIsIt");
        res.append("\n");
        res.append(this.findNotNull().toString(indentation+1));
        res.append("\n");
        return  res.toString();
    }
}
