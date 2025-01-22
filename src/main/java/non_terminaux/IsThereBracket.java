package non_terminaux;

import compiler.ErrorException;
import compiler.NotThisRule;
import terminaux.Token;

import java.util.ArrayList;

public class IsThereBracket extends NonTerminal implements CanBeEmpty{

    private Expr expr1;
    private Expr expr2;

    public IsThereBracket(){
        this.expr1 = null;
        this.expr2 = null;
    }

    public void setExpr1(Expr expr1) {
        this.expr1 = expr1;
    }

    public void setExpr2(Expr expr2) {
        this.expr2 = expr2;
    }

    @Override
    public Boolean isItEmpty() {
        return expr1 == null || expr2 == null;
    }

    public Expr getExpr1() {
        return expr1;
    }
    public Expr getExpr2() {
        return expr2;
    }

    public static IsThereBracket read(ArrayList<Token> tokens) {
        int line = tokens.getFirst().getLine();

        IsThereBracket isThereBracket = new IsThereBracket();
        if (!tokens.isEmpty() && !(tokens.getFirst().getCode()==50)){
            //on vérifie le [ en testant si on a le mot vide ou non
            if (!tokens.isEmpty() && tokens.getFirst().getCode() == 46) {
                tokens.removeFirst();
            } else {
                return isThereBracket; //on est au mot vide
            }

            //on continue, on sait que on est dans cette règle car on a lu le [
            try {
                //on lit un expr
                if (!tokens.isEmpty()) {
                    try {
                        isThereBracket.setExpr1(Expr.read(tokens));
                    } catch (NotThisRule e) {
                        throw new ErrorException("Expression incorrecte après le [" , line);
                    }
                } else {
                    throw new ErrorException("Expression incorrecte après le [" , line);
                }

                //on vérifie le ]
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 47) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("] manquant ou mal placé", line);
                }
                //on vérifie le =
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 50) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Instruction incorrecte, = manquant ou mal placé", line);
                }

                //on lit un expr
                if (!tokens.isEmpty()) {
                    try {
                        isThereBracket.setExpr2(Expr.read(tokens));
                    } catch (NotThisRule e) {
                        throw new ErrorException("Expression incorrecte après le =", line);
                    }
                } else {
                    throw new ErrorException("Expression incorrecte après le =", line);
                }
            } catch (ErrorException error){
                addError(error);
                cutTokensToLine(tokens, line);
            }
        } else {
            try{
                //on vérifie le =
                if (!tokens.isEmpty() && tokens.getFirst().getCode() == 50) {
                    tokens.removeFirst();
                } else {
                    throw new ErrorException("Instruction incorrecte, = manquant ou mal placé", line);
                }

                //on lit un expr
                if (!tokens.isEmpty()) {
                    try {
                        isThereBracket.setExpr2(Expr.read(tokens));
                    } catch (NotThisRule e) {
                        throw new ErrorException("Expression incorrecte après le =", line);
                    }
                } else {
                    throw new ErrorException("Expression incorrecte après le =", line);
                }
            } catch (ErrorException error){
                addError(error);
                cutTokensToLine(tokens, line);
            }
        }


        return isThereBracket;
    }

    public String toString(int indentation) {
        if (expr1 != null){
            StringBuilder res = new StringBuilder();
            res.append("\t".repeat(indentation));
            res.append("=\n");
            res.append("\t".repeat(indentation+1));
            res.append("indexation\n");
            res.append(expr1.toString(indentation+2));
            res.append(expr2.toString(indentation+1));
            return res.toString();
        }
        else {
            return "";
        }
    }
}
