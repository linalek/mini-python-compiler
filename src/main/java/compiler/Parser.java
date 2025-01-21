package compiler;

import terminaux.Token;
import non_terminaux.File;
import java.util.ArrayList;

public class Parser {
    private ArrayList<Token> tokens;

    public Parser(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    public File parse() {
        File.initErrors();
        return File.read(this.tokens);

    }


}
