package org.example.lab9;

import java.util.ArrayList;
import java.util.List;

public class Sentence {

    private List<Lexeme> lexemes = new ArrayList<>();

    public void addLexeme(Lexeme lexeme) {
        lexemes.add(lexeme);
    }

    public List<Lexeme> getLexemes() {
        return lexemes;
    }
}
