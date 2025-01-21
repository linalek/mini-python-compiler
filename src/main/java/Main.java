import compiler.*;
import terminaux.Token;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //TestLexeur.testLexeurFiles();

        List<ErrorException> errors = Compiler.compile(readFile("src/main/ressources/miniPython/test3.txt"));
        System.out.println(errors);

    }

    private static String readFile(String name) {
        try {
            return new String(Files.readAllBytes(Paths.get(name)));
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            return null;
        }
    }
}

