package com.tems.model;

public class EventService {
    private String serviceName;
    private double price;

    public EventService(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getPrice() {
        return price;
    }
}

