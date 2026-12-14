package org.example.lab8;

import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class PhoneStream {

    public static String findLongestWord(
            String phone, List<String> dictionary) {

        phone = phone.replaceAll("[^0-9]", "");

        List<String> numberParts = Pattern.compile("[2-9]+")
                .matcher(phone)
                .results()
                .map(match -> match.group())
                .collect(Collectors.toList());

        return dictionary.stream()

                .filter(word -> word.matches("(?i)[a-z]+"))

                .filter(word -> {
                    String digits = wordToDigits(word);

                    return numberParts.stream()
                            .anyMatch(part -> part.contains(digits));
                })

                .max(Comparator.comparingInt(String::length))

                .orElse("Слово не найдено");
    }

    private static String wordToDigits(String word) {

        StringBuilder result = new StringBuilder();

        for (char c : word.toUpperCase().toCharArray()) {

            if (c >= 'A' && c <= 'C') {
                result.append("2");
            } else if (c >= 'D' && c <= 'F') {
                result.append("3");
            } else if (c >= 'G' && c <= 'I') {
                result.append("4");
            } else if (c >= 'J' && c <= 'L') {
                result.append("5");
            } else if (c >= 'M' && c <= 'O') {
                result.append("6");
            } else if (c >= 'P' && c <= 'S') {
                result.append("7");
            } else if (c >= 'T' && c <= 'V') {
                result.append("8");
            } else if (c >= 'W' && c <= 'Z') {
                result.append("9");
            }
        }

        return result.toString();
    }
}
