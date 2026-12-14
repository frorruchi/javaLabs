package by.railway;

import by.railway.comparator.ComfortComparator;
import by.railway.model.PassengerCar;
import by.railway.model.PassengerTrain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PassengerTrainTest {

    @Test
    void testTotalPassengers() {
        PassengerTrain train = new PassengerTrain();

        train.addCar(new PassengerCar(
                "101", 40, 160, 60, 45, 850, 3));

        train.addCar(new PassengerCar(
                "102", 42, 160, 50, 38, 620, 5));

        assertEquals(83, train.getTotalPassengers());
    }

    @Test
    void testTotalBaggage() {
        PassengerTrain train = new PassengerTrain();

        train.addCar(new PassengerCar(
                "101", 40, 160, 60, 45, 850, 3));

        train.addCar(new PassengerCar(
                "102", 42, 160, 50, 38, 620, 5));

        assertEquals(1470.0, train.getTotalBaggageWeight());
    }

    @Test
    void testFindCarsByPassengers() {
        PassengerTrain train = new PassengerTrain();

        train.addCar(new PassengerCar(
                "101", 40, 160, 60, 45, 850, 3));

        train.addCar(new PassengerCar(
                "102", 42, 160, 50, 20, 620, 5));

        List<PassengerCar> result =
                train.findCarsByPassengers(30, 50);

        assertEquals(1, result.size());
        assertEquals("101", result.get(0).getNumber());
    }

    @Test
    void testComfortSorting() {
        PassengerCar first = new PassengerCar(
                "101", 40, 160, 60, 45, 850, 5);

        PassengerCar second = new PassengerCar(
                "102", 42, 160, 50, 38, 620, 2);

        ComfortComparator comparator = new ComfortComparator();

        assertTrue(comparator.compare(second, first) < 0);
    }

    @Test
    void testInvalidPassengerCount() {
        assertThrows(IllegalArgumentException.class, () ->
                new PassengerCar(
                        "101", 40, 160, 60, 70, 850, 3));
    }

    @Test
    void testInvalidComfort() {
        assertThrows(IllegalArgumentException.class, () ->
                new PassengerCar(
                        "101", 40, 160, 60, 45, 850, 9));
    }

    @Test
    void testInvalidBaggage() {
        assertThrows(IllegalArgumentException.class, () ->
                new PassengerCar(
                        "101", 40, 160, 60, 45, -1, 3));
    }

    @Test
    void testInvalidSearchRange() {
        PassengerTrain train = new PassengerTrain();

        assertThrows(IllegalArgumentException.class,
                () -> train.findCarsByPassengers(50, 30));
    }
}
