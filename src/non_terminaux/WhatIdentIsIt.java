package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class WhatIdentIsIt implements AlternativeRule{
    private ExprBis exprBis;
    private ExprParanthesis exprParanthesis;

    public WhatIdentIsIt() {
        this.exprBis = null;
        this.exprParanthesis = null;
    }

    public void setExprBis(ExprBis exprBis) {
        this.exprBis = exprBis;
    }

    public void setExprParanthesis(ExprParanthesis exprParanthesis) {
        this.exprParanthesis = exprParanthesis;
    }

    public Object findNotNull() {
        if (exprBis != null) {
            return exprBis;
        }
        if (exprParanthesis != null) {
            return exprParanthesis;
        }
        return null;
    }

    public static WhatIdentIsIt read(ArrayList<Token> tokens) throws SyntaxException {
        WhatIdentIsIt whatIdentIsIt = new WhatIdentIsIt();
        try {
            whatIdentIsIt.setExprParanthesis(ExprParanthesis.read(tokens));
        } catch (SyntaxException s1) {
            try {
                whatIdentIsIt.setExprBis(ExprBis.read(tokens));
            } catch (SyntaxException s2){
                throw new SyntaxException("Lecture de WhatIdentIsIt impossible");
            }
        }
        return whatIdentIsIt;
    }
}
