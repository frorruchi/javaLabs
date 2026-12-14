package org.example.lab8;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TextStream {

    public static String removePart(
            String text, char start, char end) {

        String regex = "(?s)"
                + Pattern.quote(String.valueOf(start))
                + ".*?"
                + Pattern.quote(String.valueOf(end));

        return Arrays.stream(text.split(regex, -1))
                .collect(Collectors.joining());
    }
}
