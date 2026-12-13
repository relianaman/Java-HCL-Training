package org.jecrcuniversity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(false)
public class OrderService {

//    @Autowired
//    private PaymentService paymentService;

//    public OrderService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

//    public void placeOrder() {
//        paymentService.pay();
//        //end of circular dependency
//        getOrderService();
//        System.out.println("Order Placed....");
//    }

//    public void getOrderService() {
//        System.out.println("Order Details....");
//    }


    //for Lazy
    private PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order Created");
    }

    public void placeOrder() {
        paymentService.pay();
        getOrderService();
        System.out.println("Order Placed....");
    }

    public void getOrderService() {
        System.out.println("Order Details....");
    }


//    //for Eager
//    private PaymentService paymentService;
//
//    public OrderService() {
//        System.out.println("Order Created");
//    }
//
//    public void placeOrder() {
//        paymentService.pay();
//        getOrderService();
//        System.out.println("Order Placed....");
//    }
//
//    public void getOrderService() {
//        System.out.println("Order Details");
//    }
}
