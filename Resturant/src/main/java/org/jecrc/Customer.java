package org.jecrc;

public class Customer {

    private int id;
    private String name;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void customer() {
        System.out.println("Customer ID: " + id);
        System.out.println("Customer Name: " + name);
    }
}