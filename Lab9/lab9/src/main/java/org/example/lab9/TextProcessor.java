package org.example.lab9;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextProcessor {

    // Разбор всего текста на абзацы
    public static List<Paragraph> parseText(String text) {

        List<Paragraph> paragraphs = new ArrayList<>();

        // Разделяем текст на абзацы
        String[] paragraphTexts = text.split("\\R\\s*\\R+");

        for (String paragraphText : paragraphTexts) {

            Paragraph paragraph = new Paragraph();

            // Разделяем абзац на предложения
            String[] sentenceTexts =
                    paragraphText.split("(?<=[.!?])\\s+");

            for (String sentenceText : sentenceTexts) {

                Sentence sentence = new Sentence();

                // Находим слова и отдельные символы
                Pattern pattern = Pattern.compile(
                        "[\\p{L}\\p{N}_]+|[^\\s]");

                Matcher matcher = pattern.matcher(sentenceText);

                while (matcher.find()) {

                    String element = matcher.group();

                    if (element.matches("[\\p{L}\\p{N}_]+")) {

                        sentence.addLexeme(new Word(element));

                    } else {

                        sentence.addLexeme(
                                new PunctuationMark(
                                        element.charAt(0)));
                    }
                }

                paragraph.addSentence(sentence);
            }

            paragraphs.add(paragraph);
        }

        return paragraphs;
    }

    // Получение всех слов, начинающихся с гласной
    public static List<Word> getWordsStartingWithVowel(
            List<Paragraph> paragraphs) {

        List<Word> result = new ArrayList<>();

        for (Paragraph paragraph : paragraphs) {

            for (Sentence sentence : paragraph.getSentences()) {

                for (Lexeme lexeme : sentence.getLexemes()) {

                    if (lexeme instanceof Word) {

                        Word word = (Word) lexeme;

                        if (word.startsWithVowel()
                                && word.getFirstConsonant()
                                != Character.MAX_VALUE) {

                            result.add(word);
                        }
                    }
                }
            }
        }

        return result;
    }

    // Сортировка слов по первой согласной букве
    
    public static List<Word> sortWords(List<Word> words) {

        words.sort(
                Comparator.comparingInt(
                        (Word word) -> Character.toLowerCase(
                                word.getFirstConsonant()))
                .thenComparing(
                        (Word word) -> word.getText().toLowerCase())
        );

        return words;
    }


    // Формирование результата
    public static String createResult(List<Word> words) {

        StringBuilder result = new StringBuilder();

        for (Word word : words) {
            result.append(word.getText()).append("\n");
        }

        return result.toString();
    }
}
