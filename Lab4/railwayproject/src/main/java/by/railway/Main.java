package by.railway;

import by.railway.comparator.ComfortComparator;
import by.railway.model.PassengerCar;
import by.railway.model.PassengerTrain;
import by.railway.reader.TrainFileReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

public class Main {
    private static final Logger logger =
            LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            TrainFileReader reader = new TrainFileReader();
            PassengerTrain train = reader.read("data/train.txt");

            System.out.println("Количество вагонов: "
                    + train.getCars().size());

            System.out.println("Всего пассажиров: "
                    + train.getTotalPassengers());

            System.out.println("Общая масса багажа: "
                    + train.getTotalBaggageWeight() + " кг");

            System.out.println("\nВагоны по уровню комфортности:");

            train.getCars().stream()
                    .sorted(new ComfortComparator())
                    .forEach(System.out::println);

            System.out.println("\nВагоны с 30–50 пассажирами:");

            for (PassengerCar car :
                    train.findCarsByPassengers(30, 50)) {
                System.out.println(car);
            }

        } catch (IOException exception) {
            logger.error("Cannot read train file", exception);
        }
    }
}