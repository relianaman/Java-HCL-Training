package org.jecrcuniversity;

import org.jecrcuniversity.sample.A;
import org.jecrcuniversity.sample.B;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.print.attribute.standard.OrientationRequested;

public class Main {
    static void main() {
        System.out.println("Hello");

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();


        //can not call like this
//        A a = new A(new B());

//        A a = new A();

//        A obj = context.getBean(A.class);
//        obj.showA();
    }
}
