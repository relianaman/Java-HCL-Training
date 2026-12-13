package org.jecrc;

import java.util.List;
import java.util.Scanner;

public class OrderService {

    private Customer customer;
    private List<Food> foods;
    private PaymentService paymentService;

    public OrderService(Customer customer,
                        List<Food> foods,
                        PaymentService paymentService) {
        this.customer = customer;
        this.foods = foods;
        this.paymentService = paymentService;
    }

    public void placeOrder() {

        Scanner sc = new Scanner(System.in);

        customer.customer();

        for (int i = 0; i < foods.size(); i++) {
            System.out.print((i + 1) + ". ");
            foods.get(i).food();
        }

        System.out.print("\nSelect food item number: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > foods.size()) {
            System.out.println("Invalid food selection.");
            return;
        }

        Food selectedFood = foods.get(choice - 1);

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        int total = selectedFood.getPrice() * quantity;

        System.out.println();

        System.out.println("Food Item: " + selectedFood.getName());
        System.out.println("Price: Rs. " + selectedFood.getPrice());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Rs. " + total);

        paymentService.pay(total);

        System.out.println("Order Placed...");
    }
}