package org.example.lab8;

import java.util.regex.Pattern;

public class TextString {

    public static String removePart(
            String text, char start, char end) {

        String regex = Pattern.quote(String.valueOf(start))
                + ".*?"
                + Pattern.quote(String.valueOf(end));

        return text.replaceAll("(?s)" + regex, "");
    }
}
