package org.example.lambda;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Function;

public class WordCounterService {

    public static void run() {

        try {

            String text = Files.readString(
                    Path.of("src/main/resources/text.txt"));

            List<String> words = Arrays.asList(
                    "Java", "Python", "Lambda", "C++");

            // Способ 1: собственный интерфейс

            WordCounter counter = (wordList, sourceText) -> {

                Map<String, Integer> result =
                        new LinkedHashMap<>();

                String[] textWords = sourceText.toLowerCase()
                        .split("[^\\p{L}\\p{N}]+");

                for (String word : wordList) {

                    int count = 0;

                    for (String textWord : textWords) {
                        if (textWord.equals(word.toLowerCase())) {
                            count++;
                        }
                    }

                    result.put(word, count);
                }

                return result;
            };

            System.out.println("Собственный интерфейс:");
            System.out.println(formatResult(
                    counter.countWords(words, text)));

            // Способ 2: стандартный интерфейс Function

            Function<String, Long> function = word ->
                    Arrays.stream(text.toLowerCase()
                            .split("[^\\p{L}\\p{N}]+"))
                            .filter(w -> w.equals(word.toLowerCase()))
                            .count();

            Map<String, Integer> result =
                    new LinkedHashMap<>();

            for (String word : words) {
                result.put(word,
                        function.apply(word).intValue());
            }

            System.out.println("Стандартный интерфейс:");
            System.out.println(formatResult(result));

        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: "
                    + e.getMessage());
        }
    }

    private static String formatResult(
            Map<String, Integer> result) {

        StringJoiner joiner =
                new StringJoiner(", ", "[", "]");

        for (Map.Entry<String, Integer> entry :
                result.entrySet()) {

            joiner.add(entry.getKey()
                    + "-" + entry.getValue());
        }

        return joiner.toString();
    }

    public static Map<String, Integer> countWithFunction(
            List<String> words, String text) {

        Function<String, Long> function = word ->
                Arrays.stream(text.toLowerCase()
                        .split("[^\\p{L}\\p{N}]+"))
                        .filter(w -> w.equals(word.toLowerCase()))
                        .count();

        Map<String, Integer> result = new LinkedHashMap<>();

        for (String word : words) {
            result.put(word, function.apply(word).intValue());
        }

        return result;
    }
}
