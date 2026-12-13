package org.jecrc;

public class Food {

    private String name;
    private int price;

    public Food(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void food() {
        System.out.println(name + " - Rs. " + price);
    }
}