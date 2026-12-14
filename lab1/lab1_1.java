// 8. Найти все четырёхзначные числа из заданной последовательности натуральных
// чисел, кратные 45, две средние цифры которых равны 7 и 9, и посчитать их количество

import java.util.Scanner;

public class lab1_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n;
        int count = 0;

        System.out.println("Введите количество чисел:");

        int k = in.nextInt();

        System.out.println("Введите числа:");

        for (int i = 0; i < k; i++) {
            n = in.nextInt();

            if (n >= 1000 && n <= 9999) {
                int second = (n / 100) % 10;
                int third = (n / 10) % 10;

                if (n % 45 == 0 && second == 7 && third == 9) {
                    System.out.println("Подходит: " + n);
                    count++;
                }
            }
        }

        System.out.println("Количество: " + count);
    }
}