package non_terminaux;

import terminaux.Integ;
import terminaux.Keyword;
import terminaux.Str;

public class Const implements AlternativeRule {
    private Integ integer;
    private Str string;
    private Keyword keywordTrue;
    private Keyword keywordFalse;
    private Keyword keywordNone;

    public Const() {
        this.integer = null;
        this.string = null;
        this.keywordTrue = null;
        this.keywordFalse = null;
        this.keywordNone = null;
    }

    public void setInteg(Integ integer) {
        this.integer = integer;
    }

    public void setStr(Str string) {
        this.string = string;
    }

    public void setKeywordTrue(Keyword keyword) {
        this.keywordTrue = keyword;
    }

    public void setKeywordFalse(Keyword keyword) {
        this.keywordFalse = keyword;
    }

    public void setKeywordNone(Keyword keyword) {
        this.keywordNone = keyword;
    }

    public Object findNotNull() {
        if (integer != null) {
            return integer;
        }
        if (string != null) {
            return string;
        }
        if (keywordTrue != null) {
            return keywordTrue;
        }
        if (keywordFalse != null) {
            return keywordFalse;
        }
        if (keywordNone != null) {
            return keywordNone;
        }
        return null;
    }
}

