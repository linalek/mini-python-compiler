package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class SimpleStmt implements AlternativeRule{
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

    public Object findNotNull(){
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
        return null;
    }
}
