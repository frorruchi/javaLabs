package by.railway.creator;

import by.railway.factory.PassengerCarFactory;
import by.railway.factory.TransportFactory;
import by.railway.model.PassengerCar;
import by.railway.model.PassengerTrain;
import by.railway.model.RailwayTransport;

public class TrainCreator {
    private final TransportFactory factory =
            new PassengerCarFactory();

    public PassengerTrain createTrain(String[][] records) {
        PassengerTrain train = new PassengerTrain();

        for (String[] record : records) {
            RailwayTransport transport = factory.create(record);

            if (transport instanceof PassengerCar) {
                train.addCar((PassengerCar) transport);
            }
        }

        return train;
    }
}