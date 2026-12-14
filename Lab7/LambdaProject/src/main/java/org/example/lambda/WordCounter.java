package org.example.lambda;

import java.util.List;
import java.util.Map;

@FunctionalInterface
public interface WordCounter {

    Map<String, Integer> countWords(
            List<String> words, String text);
}
