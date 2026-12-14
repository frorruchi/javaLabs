package by.railway.reader;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import by.railway.factory.PassengerCarFactory;
import by.railway.model.PassengerCar;
import by.railway.model.PassengerTrain;

public class TrainFileReader {
    private static final Logger logger =
            LogManager.getLogger(TrainFileReader.class);

    public PassengerTrain read(String fileName) throws IOException {
        PassengerTrain train = new PassengerTrain();
        PassengerCarFactory factory = new PassengerCarFactory();

        try (BufferedReader reader =
                     Files.newBufferedReader(Path.of(fileName))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }

                try {
                    String[] data = line.split(";", -1);

                    PassengerCar car =
                            (PassengerCar) factory.create(data);

                    train.addCar(car);
                    logger.info("Loaded car {}", car.getNumber());

                } catch (IllegalArgumentException |
                         ClassCastException exception) {

                    logger.warn("Skipped line {}: {}",
                            lineNumber, exception.getMessage());
                }
            }
        }

        logger.info("Train loaded. Cars: {}", train.getCars().size());
        return train;
    }
}