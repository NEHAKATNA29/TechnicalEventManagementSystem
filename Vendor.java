package com.tems.model;

public class Vendor extends User {

    public Vendor(String username, String password) {
        super(username, password);
    }

    public void viewOrders() {
        System.out.println("Viewing event service orders...");
    }
}

