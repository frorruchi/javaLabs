//  8. Дана матрица A(n,m). Найти количество отрицательных и нулевых
// элементов в каждой строке. Отсортировать строки матрицы по количеству
// отрицательных элементов. Если есть строки у которых число отрицательных
// элементов совпадает, то их дополнительно упорядочить по количеству нулевых
// элементов в строке.

package lab2;

import java.util.Random;
import java.util.Scanner;

public class lab2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введите размер матрицы n: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        System.out.println("Выберите способ заполнения:");
        System.out.println("1 - Ввести вручную");
        System.out.println("2 - Случайные числа");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Введите элементы матрицы:");

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = rand.nextInt(21) - 10;
                }
            }
        }

        System.out.println("Исходная матрица:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        int[] neg = new int[n];
        int[] zero = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] < 0) {
                    neg[i]++;
                }

                if (a[i][j] == 0) {
                    zero[i]++;
                }
            }
        }

        System.out.println("Количество отрицательных и нулевых элементов:");

        for (int i = 0; i < n; i++) {
            System.out.println("Строка " + (i + 1)
                    + ": отрицательных = " + neg[i]
                    + ", нулевых = " + zero[i]);
        }

        // Сортировка строк по количеству отрицательных, при равенстве - по количеству нулевых элементов
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (neg[j] > neg[j + 1]
                        || (neg[j] == neg[j + 1]
                        && zero[j] > zero[j + 1])) {

                    // Меняем строки матрицы местами
                    for (int k = 0; k < n; k++) {
                        int temp = a[j][k];
                        a[j][k] = a[j + 1][k];
                        a[j + 1][k] = temp;
                    }

                    // Меняем количество отрицательных элементов
                    int tempNeg = neg[j];
                    neg[j] = neg[j + 1];
                    neg[j + 1] = tempNeg;

                    // Меняем количество нулевых элементов
                    int tempZero = zero[j];
                    zero[j] = zero[j + 1];
                    zero[j + 1] = tempZero;
                }
            }
        }

        System.out.println("Отсортированная матрица:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Количество элементов после сортировки:");

        for (int i = 0; i < n; i++) {
            System.out.println("Строка " + (i + 1)
                    + ": отрицательных = " + neg[i]
                    + ", нулевых = " + zero[i]);
        }

        sc.close();
    }
}
