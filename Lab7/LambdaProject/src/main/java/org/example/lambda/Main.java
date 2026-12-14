package org.example.lambda;

public class Main {

    public static void main(String[] args) {

        System.out.println("ЗАДАНИЕ 8");
        WordCounterService.run();

        System.out.println("\nЗАДАНИЕ 20");
        System.out.println("Факториал 5 = "
                + Factorial.calculate(5));

        System.out.println("\nЗАДАНИЕ 32");
        ArrayUtils.run();
    }
}
