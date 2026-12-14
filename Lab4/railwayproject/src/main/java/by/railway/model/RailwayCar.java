package by.railway.model;

public abstract class RailwayCar extends RailwayTransport {
    protected int capacity;

    public RailwayCar(String number, double weight,
                      int maxSpeed, int capacity) {
        super(number, weight, maxSpeed);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }
}