package com.tems.model;

public class Order {
    private EventService service;
    private String status;

    public Order(EventService service) {
        this.service = service;
        this.status = "Order Placed";
    }

    public void showOrder() {
        System.out.println(service.getServiceName() + " | Status: " + status);
    }
}

