package org.example.lambda;

import java.util.function.Function;

public class Factorial {

    public static long calculate(int n) {

        Function<Integer, Long> factorial = number -> {

            if (number < 0 || number > 20) {
                throw new IllegalArgumentException(
                        "Число должно быть от 0 до 20");
            }

            long result = 1;

            for (int i = 1; i <= number; i++) {
                result *= i;
            }

            return result;
        };

        return factorial.apply(n);
    }
}
