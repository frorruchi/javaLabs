package org.example.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class WordCounterTest {

    @Test
    void testCustomInterface() {
        String text = "Java Java Python Lambda Java Python";

        List<String> words =
                Arrays.asList("Java", "Python", "Lambda", "Code");

        WordCounter counter = (wordList, sourceText) -> {
            Map<String, Integer> result = new java.util.LinkedHashMap<>();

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

        Map<String, Integer> result =
                counter.countWords(words, text);

        assertEquals(3, result.get("Java"));
        assertEquals(2, result.get("Python"));
        assertEquals(1, result.get("Lambda"));
        assertEquals(0, result.get("Code"));
    }

    @Test
    void testStandardInterface() {
        String text = "Java Java Python Lambda Java Python";

        List<String> words =
                Arrays.asList("Java", "Python", "Lambda", "Code");

        Map<String, Integer> result =
                WordCounterService.countWithFunction(words, text);

        assertEquals(3, result.get("Java"));
        assertEquals(2, result.get("Python"));
        assertEquals(1, result.get("Lambda"));
        assertEquals(0, result.get("Code"));
    }
}
