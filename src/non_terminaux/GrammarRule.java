package non_terminaux;


import terminaux.Token;
import java.util.ArrayList;

public interface GrammarRule {
    void read(ArrayList<Token> tokens) throws SyntaxException;
}
