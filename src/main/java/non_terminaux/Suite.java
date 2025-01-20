package non_terminaux;

import compiler.SyntaxException;
import terminaux.Token;

import java.util.ArrayList;

public class Suite extends NonTerminal implements AlternativeRule {
    private Line line;
    private Block block;

    public Suite() {
        this.line = null;
        this.block = null;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    public void setLine(Line line) {
        this.line = line;
    }

    @Override
    public NonTerminal findNotNull(){
        if (this.line != null) {
            return this.line;
        }
        if (this.block != null) {
            return this.block;
        }
        return null;
    }

    public static Suite read(ArrayList<Token> tokens) throws SyntaxException {
        System.out.println("read "+ new Throwable().getStackTrace()[0].getClassName().split("\\.")[1]);

        Suite suite = new Suite();
        try {
            suite.setLine(Line.read(tokens));
        } catch (SyntaxException s1) {
            try {
                suite.setBlock(Block.read(tokens));
            } catch (SyntaxException s2){
                throw new SyntaxException("Lecture de Suite impossible, à la ligne : "+ tokens.getFirst().getLine());
            }
        }
        return suite;
    }

    public String toString(int indentation) {
        StringBuilder res = new StringBuilder();
        res.append("\t".repeat(indentation));
        res.append("\n");
        //res.append("suite\n");
        res.append(this.findNotNull().toString(indentation+1));
        return  res.toString();
    }
}