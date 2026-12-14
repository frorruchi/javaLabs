// 8. Определить класс Треугольник на плоскости, вершины которого имеют тип Точка. Определить площадь и периметр треугольника. Создать массив/список/множество объектов и подсчитать количество треугольников разного типа (равносторонний, равнобедренный, прямоугольный, произвольный). Определить для каждой группы наибольший и наименьший по площади (периметру) объект.

package com.example;

import java.util.ArrayList;
import java.util.Scanner;

class Point {
    double x;
    double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point p) {
        double dx = x - p.x;
        double dy = y - p.y;

        return Math.sqrt(dx * dx + dy * dy);
    }
}

class Triangle {
    Point a;
    Point b;
    Point c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double sideA() {
        return b.distance(c);
    }

    public double sideB() {
        return a.distance(c);
    }

    public double sideC() {
        return a.distance(b);
    }

    public double perimeter() {
        return sideA() + sideB() + sideC();
    }

    public double area() {
        double p = perimeter() / 2;

        return Math.sqrt(p * (p - sideA())
                * (p - sideB()) * (p - sideC()));
    }

    public boolean isEquilateral() {
        double a = sideA();
        double b = sideB();
        double c = sideC();

        return Math.abs(a - b) < 0.000001
                && Math.abs(b - c) < 0.000001;
    }

    public boolean isIsosceles() {
        double a = sideA();
        double b = sideB();
        double c = sideC();

        boolean equal = Math.abs(a - b) < 0.000001
                || Math.abs(a - c) < 0.000001
                || Math.abs(b - c) < 0.000001;

        return equal && !isEquilateral();
    }

    public boolean isRight() {
        double a = sideA();
        double b = sideB();
        double c = sideC();

        double max = Math.max(a, Math.max(b, c));

        return Math.abs(a * a + b * b + c * c
                - 2 * max * max) < 0.000001;
    }

    public boolean isArbitrary() {
        double a = sideA();
        double b = sideB();
        double c = sideC();

        boolean different = Math.abs(a - b) >= 0.000001
                && Math.abs(a - c) >= 0.000001
                && Math.abs(b - c) >= 0.000001;

        return different && !isRight();
    }

    public String getType() {
        if (isEquilateral()) {
            return "Равносторонний";
        } else if (isIsosceles()) {
            return "Равнобедренный";
        } else if (isRight()) {
            return "Прямоугольный";
        } else {
            return "Произвольный";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Triangle> triangles = new ArrayList<Triangle>();

        System.out.print("Введите количество треугольников: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Треугольник " + (i + 1));

            System.out.print("Координаты первой точки x y: ");
            Point a = new Point(sc.nextDouble(), sc.nextDouble());

            System.out.print("Координаты второй точки x y: ");
            Point b = new Point(sc.nextDouble(), sc.nextDouble());

            System.out.print("Координаты третьей точки x y: ");
            Point c = new Point(sc.nextDouble(), sc.nextDouble());

            triangles.add(new Triangle(a, b, c));
        }

        String[] names = {
            "Равносторонние",
            "Равнобедренные",
            "Прямоугольные",
            "Произвольные"
        };

        for (int i = 0; i < triangles.size(); i++) {
            Triangle t = triangles.get(i);

            System.out.printf("%nТреугольник %d: %s, площадь %.2f, периметр %.2f%n",
                    i + 1, t.getType(), t.area(), t.perimeter());
        }

        for (int type = 0; type < 4; type++) {
            int count = 0;

            Triangle minArea = null;
            Triangle maxArea = null;
            Triangle minPerimeter = null;
            Triangle maxPerimeter = null;

            for (int i = 0; i < triangles.size(); i++) {
                Triangle t = triangles.get(i);
                boolean matches = false;

                if (type == 0 && t.isEquilateral()) {
                    matches = true;
                }
                if (type == 1 && t.isIsosceles()) {
                    matches = true;
                }
                if (type == 2 && t.isRight()) {
                    matches = true;
                }
                if (type == 3 && t.isArbitrary()) {
                    matches = true;
                }

                if (matches) {
                    count++;

                    if (minArea == null || t.area() < minArea.area()) {
                        minArea = t;
                    }
                    if (maxArea == null || t.area() > maxArea.area()) {
                        maxArea = t;
                    }
                    if (minPerimeter == null
                            || t.perimeter() < minPerimeter.perimeter()) {
                        minPerimeter = t;
                    }
                    if (maxPerimeter == null
                            || t.perimeter() > maxPerimeter.perimeter()) {
                        maxPerimeter = t;
                    }
                }
            }

            System.out.println("\n" + names[type]);
            System.out.println("Количество: " + count);

            if (count > 0) {
                System.out.printf("Минимальная площадь: %.2f%n", minArea.area());
                System.out.printf("Максимальная площадь: %.2f%n", maxArea.area());
                System.out.printf("Минимальный периметр: %.2f%n",
                        minPerimeter.perimeter());
                System.out.printf("Максимальный периметр: %.2f%n",
                        maxPerimeter.perimeter());
            } else {
                System.out.println("Таких треугольников нет.");
            }
        }

        sc.close();
    }
}
