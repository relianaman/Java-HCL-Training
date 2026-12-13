package org.jecrcuniversity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy(false)
public class PaymentService {

//    @Autowired
//    private OrderService orderService;

//    public PaymentService(OrderService orderService) {
//        this.orderService = orderService;
//    }

//    public void pay() {
//        //orderService.placeOrder();
//        System.out.println("Payment Done....");
//    }


    //for Lazy
    public PaymentService() {
        System.out.println("Payment Created");
    }

    public void pay() {
        System.out.println("Payment Done....");
    }
}
