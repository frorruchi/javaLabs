// 28. Переставить местами в натуральном числе n из заданной последовательности
// чисел, сумма цифр которых чётная, первую и последнюю цифры.

import java.util.Scanner;

public class lab1_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько чисел будет в последовательности? ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Введите натуральное число: ");
            int number = scanner.nextInt();

            int temp = number;
            int sum = 0;

            while (temp > 0) {
                sum = sum + (temp % 10);
                temp = temp / 10;
            }

            if (sum % 2 == 0) {
                String str = String.valueOf(number);

                if (str.length() == 1) {
                    System.out.println("-> Сумма цифр чётная (" + sum + "). Число из 1 цифры: " + number);
                } else {
                    char firstDigit = str.charAt(0);
                    char lastDigit = str.charAt(str.length() - 1);
                    String middle = str.substring(1, str.length() - 1); 

                    String swappedStr = lastDigit + middle + firstDigit;
                    int newNumber = Integer.parseInt(swappedStr);

                    System.out.println("-> Сумма цифр чётная (" + sum + "). Результат: " + newNumber);
                }
            }
            else {
                System.out.println("-> Сумма цифр нечётная (" + sum + "). Число не меняем: " + number);
            }
        }

        scanner.close();
    }
}