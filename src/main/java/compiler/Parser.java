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
        File file = null;
        File.initErrors();
        while (!tokens.isEmpty()) {
            try {
                file = File.read(this.tokens);
                return file;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                break;
            }
        }
        return file;
    }


}
