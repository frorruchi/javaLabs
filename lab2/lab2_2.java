// 18. Округлить все элементы матрицы до целого числа, в строках с
// четным номером — с недостатком, в строках с нечетным номером — с
// избытком).

package lab2;

import java.util.Random;
import java.util.Scanner;

public class lab2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введите размер матрицы n: ");
        int n = sc.nextInt();

        double[][] a = new double[n][n];

        System.out.println("Выберите способ заполнения:");
        System.out.println("1 - Ввести вручную");
        System.out.println("2 - Случайные числа");
        int choice = sc.nextInt();

        // Заполнение матрицы
        if (choice == 1) {
            System.out.println("Введите элементы матрицы:");

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextDouble();
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = rand.nextDouble() * 20 - 10;
                }
            }
        }

        // Вывод исходной матрицы
        System.out.println("Исходная матрица:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%.2f\t", a[i][j]);
            }
            System.out.println();
        }

        // Округление элементов
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i % 2 == 0) {
                    // Нечетная строка: округление вверх
                    a[i][j] = Math.ceil(a[i][j]);
                } else {
                    // Четная строка: округление вниз
                    a[i][j] = Math.floor(a[i][j]);
                }
            }
        }

        // Вывод результата
        System.out.println("Матрица после округления:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((int) a[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
