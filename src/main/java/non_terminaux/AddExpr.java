package non_terminaux;

import compiler.SyntaxException;
import terminaux.Ident;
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

    public static AddExpr read(ArrayList<Token> tokens) throws SyntaxException {
        AddExpr addExpr = new AddExpr();
        ArrayList<Token> copyTokens = new ArrayList<>(tokens);

        //on lit un mulExpr
        if (!tokens.isEmpty()) {
            try {
                addExpr.setMulExpr(MulExpr.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un MulExpr dans un addExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un addExpr impossible : MulExpr nécessaire`, à la ligne : "+ tokens.getFirst().getLine());
        }
        //on lit un addExprBis
        if (!tokens.isEmpty()) {
            try {
                addExpr.setAddExprBis(AddExprBis.read(tokens));
            } catch (SyntaxException e) {
                tokens = copyTokens;
                throw new SyntaxException("Lecture d'un addExprBis dans un addExpr impossible :" + e.getMessage()+", à la ligne : "+ tokens.getFirst().getLine());
            }
        } else {
            tokens = copyTokens;
            throw new SyntaxException("Lecture d'un addExpr impossible : addExprBis nécessaire après un mulExpr, à la ligne : "+ tokens.getFirst().getLine());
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
