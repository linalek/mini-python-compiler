package compiler;

import terminaux.Token;
import non_terminaux.File;
import java.util.ArrayList;

public class Parser {
    private ArrayList<Token> tokens;
    private ArrayList<String> errors;

    public Parser(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    public File parse() {
        File file = null;
        while (!tokens.isEmpty()) {
            try {
                file = File.read(this.tokens);
                return file;
            } catch (Exception e) {
                errors.add(e.getMessage());
            }
        }
        System.out.println(errors);
        return file;
    }


}
