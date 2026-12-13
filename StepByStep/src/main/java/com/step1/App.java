package com.step1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring2.xml");

//        Alien obj = (Alien) context.getBean("alien");
//        obj.code();

//        Calculate obj2 = (Calculate) context.getBean("cal");
//        obj2.cal();

        Alien obj3 = (Alien) context.getBean("alien1");
        obj3.code();

        Alien obj4 = (Alien) context.getBean("alien1");
        obj4.code();

        Laptop obj5 = (Laptop) context.getBean("laptop");
    }
}
