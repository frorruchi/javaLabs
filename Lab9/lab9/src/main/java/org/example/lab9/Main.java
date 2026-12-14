package org.example.lab9;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            // Читаем исходный текст
            String text = Files.readString(
                    Path.of("input.txt"),
                    StandardCharsets.UTF_8);

            // Заменяем табуляции и последовательности пробелов
            text = text.replaceAll("[\\t ]+", " ");

            // Разбираем текст
            List<Paragraph> paragraphs =
                    TextProcessor.parseText(text);

            // Получаем слова, начинающиеся с гласных
            List<Word> words =
                    TextProcessor.getWordsStartingWithVowel(
                            paragraphs);

            // Сортируем слова
            TextProcessor.sortWords(words);

            // Формируем результат
            String result =
                    TextProcessor.createResult(words);

            // Записываем результат в файл
            Files.writeString(
                    Path.of("output.txt"),
                    result,
                    StandardCharsets.UTF_8);

            System.out.println("Обработка завершена!");
            System.out.println("Найдено слов: " + words.size());
            System.out.println("Результат записан в output.txt");

            System.out.println("\nОтсортированные слова:");
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
