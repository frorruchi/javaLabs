package by.railway.factory;

import by.railway.model.RailwayTransport;

public abstract class TransportFactory {
    public abstract RailwayTransport create(String[] data);
}