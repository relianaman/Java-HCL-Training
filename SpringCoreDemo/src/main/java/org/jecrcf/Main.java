package org.jecrcf;

import org.jecrcf.payment.paymentService;
import org.jecrcuniversity.cartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        System.out.println("Hello");

//        OrderService obj = new OrderService();
//        obj.placeOrder();

//        paymentService service = new paymentService();
//        OrderService order = new OrderService(service);
//        order.placeOrder();

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();


//        paymentService payment = context.getBean(paymentService.class);
//        payment.pay();

//        System.out.println("--Added from External JAR--");
//        cartService carcs = new cartService();
//        carcs.addToCart();

//        //Use case 1
//        User user = context.getBean(User.class);
//        System.out.println(user.getName());
//        System.out.println(user.getAge());
//
//        //Use case 2
//        cartService cart = context.getBean(cartService.class);
//        cart.addToCart();
    }
}
