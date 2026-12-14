
package by.city;

import java.util.ArrayList;
import java.util.List;

public class City {

    private String name;
    private List<Street> streets = new ArrayList<>();

    public City(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid city name");
        }

        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Внутренний класс
    public class Street {

        private String streetName;
        private String type;
        private double size;

        public Street(String streetName, String type, double size) {
            if (streetName == null || streetName.isBlank()
                    || type == null || type.isBlank() || size <= 0) {
                throw new IllegalArgumentException("Invalid street data");
            }

            this.streetName = streetName;
            this.type = type;
            this.size = size;
        }

        public String getStreetName() {
            return streetName;
        }

        public String getType() {
            return type;
        }

        public double getSize() {
            return size;
        }

        public void printInfo() {
            System.out.println(type + ": " + streetName
                    + ", размер: " + size);
        }
    }

    public void addStreet(String streetName, String type, double size) {
        Street street = new Street(streetName, type, size);
        streets.add(street);
    }

    public List<Street> getStreets() {
        return streets;
    }

    public int getStreetCount() {
        return streets.size();
    }

    public void printInfo() {
        System.out.println("Город: " + name);

        for (Street street : streets) {
            street.printInfo();
        }
    }
}
