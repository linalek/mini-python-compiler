package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public abstract class NonTerminal {
    public abstract String toString(int indent);
}
