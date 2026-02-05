package com.tems;

import com.tems.model.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Technical Event Management System ===");

        Admin admin = new Admin("admin", "admin123");
        Vendor vendor = new Vendor("vendor", "vendor123");
        User user = new User("user", "user123");

        if (user.login("user", "user123")) {
            System.out.println("User logged in successfully.");
        }

        EventService soundSystem = new EventService("Sound System", 5000);
        Order order = new Order(soundSystem);

        System.out.println("Order placed:");
        order.showOrder();

        vendor.viewOrders();
        admin.viewSystemStatus();
    }
}

