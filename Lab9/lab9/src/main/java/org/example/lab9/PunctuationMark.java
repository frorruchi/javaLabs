package org.example.lab9;

public class PunctuationMark implements Lexeme {

    private Symbol symbol;

    public PunctuationMark(char value) {
        symbol = new Symbol(value);
    }

    @Override
    public String getText() {
        return symbol.toString();
    }

    @Override
    public String toString() {
        return getText();
    }
}
