package com.tems.model;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    public void viewSystemStatus() {
        System.out.println("System running normally.");
    }
}

