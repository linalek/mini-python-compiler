package non_terminaux;

import terminaux.Token;

import java.util.ArrayList;

public class IsThereElse implements CanBeEmpty{
    private Suite suite;

    public IsThereElse(){
        this.suite = null;
    }

    public void setSuite(Suite suite) {
        this.suite = suite;
    }

    @Override
    public Boolean isItEmpty() {
        return suite == null;
    }

    public Suite getSuite() {
        return suite;
    }

    public static IsThereElse read(ArrayList<Token> tokens) throws SyntaxException {
        return null;
    }
}
