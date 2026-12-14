
package by.city;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CityTest {

    @Test
    void testCityCreation() {
        City city = new City("Минск");

        assertEquals("Минск", city.getName());
        assertEquals(0, city.getStreetCount());
    }

    @Test
    void testAddStreet() {
        City city = new City("Минск");

        city.addStreet("Сурганова", "Улица", 4000);

        assertEquals(1, city.getStreetCount());
    }

    @Test
    void testAddDifferentObjects() {
        City city = new City("Минск");

        city.addStreet("Независимости", "Проспект", 15000);
        city.addStreet("Сурганова", "Улица", 4000);
        city.addStreet("Победы", "Площадь", 500);

        assertEquals(3, city.getStreetCount());
    }

    @Test
    void testStreetInformation() {
        City city = new City("Минск");

        city.addStreet("Независимости", "Проспект", 15000);

        City.Street street = city.getStreets().get(0);

        assertEquals("Независимости", street.getStreetName());
        assertEquals("Проспект", street.getType());
        assertEquals(15000, street.getSize());
    }

    @Test
    void testInnerClassCreation() {
        City city = new City("Минск");

        City.Street street =
                city.new Street("Сурганова", "Улица", 4000);

        assertNotNull(street);
        assertEquals("Сурганова", street.getStreetName());
    }

    @Test
    void testStreetSorting() {
        City city = new City("Минск");

        city.addStreet("Сурганова", "Улица", 4000);
        city.addStreet("Академическая", "Улица", 2000);
        city.addStreet("Независимости", "Проспект", 15000);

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

        List<City.Street> streets = city.getStreets();

        assertEquals("Академическая",
                streets.get(0).getStreetName());

        assertEquals("Независимости",
                streets.get(1).getStreetName());

        assertEquals("Сурганова",
                streets.get(2).getStreetName());
    }

    @Test
    void testInvalidCityName() {
        assertThrows(IllegalArgumentException.class,
                () -> new City(""));
    }

    @Test
    void testInvalidStreetName() {
        City city = new City("Минск");

        assertThrows(IllegalArgumentException.class,
                () -> city.addStreet("", "Улица", 1000));
    }

    @Test
    void testInvalidStreetSize() {
        City city = new City("Минск");

        assertThrows(IllegalArgumentException.class,
                () -> city.addStreet("Сурганова", "Улица", -100));
    }

    @Test
    void testInvalidStreetType() {
        City city = new City("Минск");

        assertThrows(IllegalArgumentException.class,
                () -> city.addStreet("Сурганова", "", 1000));
    }
}
