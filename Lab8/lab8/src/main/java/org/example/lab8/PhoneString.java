package org.example.lab8;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PhoneString {

    public static String findLongestWord(
            String phone, List<String> dictionary) {

        phone = phone.replaceAll("[^0-9]", "");

        String longestWord = "";

        Pattern pattern = Pattern.compile("[2-9]+");
        Matcher matcher = pattern.matcher(phone);

        while (matcher.find()) {

            String numberPart = matcher.group();

            for (String word : dictionary) {

                if (!word.matches("(?i)[a-z]+")) {
                    continue;
                }

                String wordDigits = wordToDigits(word);

                if (numberPart.contains(wordDigits)
                        && word.length() > longestWord.length()) {

                    longestWord = word;
                }
            }
        }

        if (longestWord.isEmpty()) {
            return "Слово не найдено";
        }

        return longestWord;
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
