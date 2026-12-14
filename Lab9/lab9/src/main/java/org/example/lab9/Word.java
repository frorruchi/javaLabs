package org.example.lab9;

import java.util.ArrayList;
import java.util.List;

public class Word implements Lexeme {

    private List<Symbol> symbols = new ArrayList<>();

    public Word(String text) {
        for (char c : text.toCharArray()) {
            symbols.add(new Symbol(c));
        }
    }

    @Override
    public String getText() {
        StringBuilder result = new StringBuilder();

        for (Symbol symbol : symbols) {
            result.append(symbol.getValue());
        }

        return result.toString();
    }

    public char getFirstConsonant() {

        String vowels = "аеёиоуыэюяaeiou";

        for (Symbol symbol : symbols) {
            char c = Character.toLowerCase(symbol.getValue());

            if (Character.isLetter(c) && !vowels.contains(String.valueOf(c))) {
                return c;
            }
        }

        return Character.MAX_VALUE;
    }

    public boolean startsWithVowel() {

        if (symbols.isEmpty()) {
            return false;
        }

        String vowels = "аеёиоуыэюяaeiou";

        char first = Character.toLowerCase(
                symbols.get(0).getValue());

        return vowels.contains(String.valueOf(first));
    }

    @Override
    public String toString() {
        return getText();
    }
}
