package by.railway.factory;

import by.railway.model.PassengerCar;
import by.railway.model.RailwayTransport;

public class PassengerCarFactory extends TransportFactory {

    @Override
    public RailwayTransport create(String[] data) {
        if (data.length != 8 || !data[0].equals("PASSENGER")) {
            throw new IllegalArgumentException("Invalid record format");
        }

        return new PassengerCar(
                data[1],
                Double.parseDouble(data[2]),
                Integer.parseInt(data[3]),
                Integer.parseInt(data[4]),
                Integer.parseInt(data[5]),
                Double.parseDouble(data[6]),
                Integer.parseInt(data[7])
        );
    }
}