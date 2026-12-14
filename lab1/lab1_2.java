// 18. В заданной последовательности натуральных чисел для всех трех-, четырех- и
// пятизначных чисел определить, образуют ли цифры натурального числа убывающую
// последовательность. Вывести соответствующее сообщение.

import java.util.Scanner;

public class lab1_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько чисел будет в последовательности? ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Введите натуральное число: ");
            int number = scanner.nextInt();

            if (number >= 100 && number <= 99999) {
                
                int temp = number;
                boolean isDecreasing = true;

                int rightDigit = temp % 10;
                temp = temp / 10;

                while (temp > 0) {
                    int leftDigit = temp % 10; 
                    if (leftDigit <= rightDigit) {
                        isDecreasing = false;
                        break; 
                    }

                    rightDigit = leftDigit; 
                    temp = temp / 10;
                }

                if (isDecreasing) {
                    System.out.println("Число " + number + " образует убывающую последовательность.");
                } else {
                    System.out.println("Число " + number + " НЕ образует убывающую последовательность.");
                }

            } else {
                System.out.println("Число " + number + " не 3-, 4- или 5-значное");
            }
        }

        scanner.close();
    }
}