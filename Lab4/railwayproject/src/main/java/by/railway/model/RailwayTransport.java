package by.railway.model;

public abstract class RailwayTransport {
    protected String number;
    protected double weight;
    protected int maxSpeed;

    public RailwayTransport(String number, double weight, int maxSpeed) {
        this.number = number;
        this.weight = weight;
        this.maxSpeed = maxSpeed;
    }

    public String getNumber() {
        return number;
    }

    public double getWeight() {
        return weight;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }
}