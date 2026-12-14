package by.railway.model;

public class Locomotive extends RailwayTransport {
    private int power;

    public Locomotive(String number, double weight,
                      int maxSpeed, int power) {
        super(number, weight, maxSpeed);
        this.power = power;
    }

    public int getPower() {
        return power;
    }
}