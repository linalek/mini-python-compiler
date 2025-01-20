package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class SimpleStmt extends NonTerminal implements AlternativeRule{
    private Return returnItem;
    private Affectation affectation;
    private ExprIsThereBracket exprIsThereBracket;
    private Print print;

    public SimpleStmt(){
        returnItem = null;
        affectation = null;
        exprIsThereBracket = null;
        print = null;
    }

    public void setAffectation(Affectation affectation) {
        this.affectation = affectation;
    }

    public void setExprIsThereBracket(ExprIsThereBracket exprIsThereBracket) {
        this.exprIsThereBracket = exprIsThereBracket;
    }

    public void setPrint(Print print) {
        this.print = print;
    }

    public void setReturnItem(Return returnItem) {
        this.returnItem = returnItem;
    }

    public NonTerminal findNotNull(){
        if (affectation != null){
           return affectation;
        }
        if (exprIsThereBracket != null){
            return exprIsThereBracket;
        }
        if (print != null){
            return print;
        }
        if (returnItem != null){
            return returnItem;
        }
        return null;
    }


    public static SimpleStmt read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        SimpleStmt simpleStmt = new SimpleStmt();
        try { //on essaye return
            simpleStmt.setReturnItem(Return.read(tokens));
        } catch (SyntaxException s1){
            try { //on essaye print
                simpleStmt.setPrint(Print.read(tokens));
            }
            catch (SyntaxException s2){
                try {
                    //on lit affectation s'il y a un = en 2ᵉ position (LL2 ici)
                    if (tokens.size()>=2 && tokens.get(1).getCode()==50) {
                        simpleStmt.setAffectation(Affectation.read(tokens));
                    } else { //sinon, on essaye ExprIsThereBracket
                        simpleStmt.setExprIsThereBracket(ExprIsThereBracket.read(tokens));
                    }
                } catch (SyntaxException s){
                    throw new SyntaxException("Lecture de simple stmt impossible, à la ligne : "+ tokens.getFirst().getLine());
                }
            }
        }

        return simpleStmt;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("\n");
        //res.append("simple_stmt\n");
        res.append(this.findNotNull().toString(indentation+1));
        return  res.toString();
    }
}
