package org.example.lab8;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Задание 1: удаление части текста
        System.out.println("ЗАДАНИЕ 1");
        System.out.print("Введите текст: ");
        String text = scanner.nextLine();

        System.out.print("Введите начальный символ: ");
        char start = scanner.nextLine().charAt(0);

        System.out.print("Введите конечный символ: ");
        char end = scanner.nextLine().charAt(0);

        System.out.println("\nРезультат String:");
        System.out.println(TextString.removePart(text, start, end));

        System.out.println("\nРезультат Stream:");
        System.out.println(TextStream.removePart(text, start, end));


        // Задание 2: поиск слова в телефонном номере
        System.out.println("\nЗАДАНИЕ 2");

        System.out.print("Введите телефонный номер: ");
        String phone = scanner.nextLine();

        System.out.println("Введите слова словаря через пробел:");
        String dictionaryText = scanner.nextLine();

        List<String> dictionary =
                Arrays.asList(dictionaryText.split("\\s+"));

        System.out.println("\nРезультат String:");
        System.out.println(
                PhoneString.findLongestWord(phone, dictionary));

        System.out.println("\nРезультат Stream:");
        System.out.println(
                PhoneStream.findLongestWord(phone, dictionary));

        scanner.close();
    }
}
