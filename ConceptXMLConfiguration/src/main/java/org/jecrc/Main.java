package org.jecrc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        OrderService order = context.getBean(OrderService.class);
//        order.placeOrder();

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
//        OrderService order = context.getBean(OrderService.class);
//        order.placeOrder();

        //get bean by id
//        OrderService order2 = context.getBean("orderService1", OrderService.class);
//        order2.placeOrder();
//        PaymentService payment = context.getBean("paymentService1", PaymentService.class);
//        payment.pay();

        //call by name attribute
//        OrderService order3 = context.getBean("orderServiceBean", OrderService.class);
//        order3.placeOrder();
//        PaymentService payment = context.getBean("paymentService1", PaymentService.class);
//        payment.pay();

        //dependency injection by xml
        OrderService order4 = context.getBean("orderService", OrderService.class);
        order4.placeOrder();

    }
}
