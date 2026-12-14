package by.railway.model;

public class PassengerCar extends RailwayCar {
    private int passengers;
    private double baggageWeight;
    private int comfort;

    public PassengerCar(String number, double weight,
                        int maxSpeed, int capacity,
                        int passengers, double baggageWeight,
                        int comfort) {
        super(number, weight, maxSpeed, capacity);

        if (weight <= 0 || maxSpeed <= 0 || capacity <= 0) {
            throw new IllegalArgumentException("Invalid basic data");
        }

        if (passengers < 0 || passengers > capacity) {
            throw new IllegalArgumentException("Invalid passengers");
        }

        if (baggageWeight < 0) {
            throw new IllegalArgumentException("Invalid baggage");
        }

        if (comfort < 1 || comfort > 5) {
            throw new IllegalArgumentException("Invalid comfort");
        }

        this.passengers = passengers;
        this.baggageWeight = baggageWeight;
        this.comfort = comfort;
    }

    public int getPassengers() {
        return passengers;
    }

    public double getBaggageWeight() {
        return baggageWeight;
    }

    public int getComfort() {
        return comfort;
    }

    @Override
    public String toString() {
        return "Вагон " + number
                + ", пассажиры: " + passengers
                + ", багаж: " + baggageWeight
                + ", комфорт: " + comfort;
    }
}