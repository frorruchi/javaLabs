package by.railway.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PassengerTrain {
    private final List<PassengerCar> cars = new ArrayList<>();

    public void addCar(PassengerCar car) {
        cars.add(car);
    }

    public List<PassengerCar> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public int getTotalPassengers() {
        int total = 0;

        for (PassengerCar car : cars) {
            total += car.getPassengers();
        }

        return total;
    }

    public double getTotalBaggageWeight() {
        double total = 0;

        for (PassengerCar car : cars) {
            total += car.getBaggageWeight();
        }

        return total;
    }

    public List<PassengerCar> findCarsByPassengers(int min, int max) {

        if (min < 0 || max < min) {
        throw new IllegalArgumentException("Invalid range");
        }

        return cars.stream()
            .filter(car -> car.getPassengers() >= min
                    && car.getPassengers() <= max)
            .collect(Collectors.toList());
    }
}