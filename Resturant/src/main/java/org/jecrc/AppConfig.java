package org.jecrc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public Customer createCustomer() {
        return new Customer(101, "Naman");
    }

    @Bean
    public Food createPizza() {
        return new Food("Pizza", 350);
    }

    @Bean
    public Food createBurger() {
        return new Food("Burger", 150);
    }

    @Bean
    public Food createPasta() {
        return new Food("Pasta", 250);
    }

    @Bean
    public PaymentService createPaymentService() {
        return new PaymentService();
    }

    @Bean
    public OrderService createOrderService(Customer customer, List<Food> foods, PaymentService paymentService) {
        return new OrderService(customer, foods, paymentService);
    }
}