
package by.city;

import java.util.Collections;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        City city = new City("Минск");

        city.addStreet("Независимости", "Проспект", 15000);
        city.addStreet("Победителей", "Проспект", 9000);
        city.addStreet("Сурганова", "Улица", 4000);
        city.addStreet("Октябрьская", "Улица", 2500);
        city.addStreet("Победы", "Площадь", 500);

        System.out.println("Информация о городе:");
        city.printInfo();

        // Анонимный класс
        Comparator<City.Street> comparator =
                new Comparator<City.Street>() {

            @Override
            public int compare(City.Street s1, City.Street s2) {
                return s1.getStreetName().compareTo(
                        s2.getStreetName());
            }
        };

        Collections.sort(city.getStreets(), comparator);

        System.out.println("\nПосле сортировки:");
        city.printInfo();
    }
}
