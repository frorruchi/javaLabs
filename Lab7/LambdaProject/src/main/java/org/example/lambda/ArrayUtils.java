package org.example.lambda;

import java.util.Arrays;

public class ArrayUtils {

    public static <T> T[] removeDuplicates(T[] array) {

        return Arrays.stream(array)
                .distinct()
                .toArray(size -> Arrays.copyOf(array, size));
    }

    public static void run() {

        String[] array = {
                "Java", "Python", "Java", "C++", "Python"
        };

        System.out.println("Исходный массив: "
                + Arrays.toString(array));

        System.out.println("Без дубликатов: "
                + Arrays.toString(removeDuplicates(array)));
    }
}
