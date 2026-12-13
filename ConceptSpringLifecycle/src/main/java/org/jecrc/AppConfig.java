package org.jecrc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.jecrc")
public class AppConfig {
//    @Bean
//    public String createBean() {
//        return "Hello From Bean";
//    }
//
//    @Bean
//    public int createSum() {
//        int a = 10;
//        int b = 20;
//        return a+b;
//    }

//    //Method declaration without bean
//    public void demo() {
//        System.out.println("Demo return....");
//    }

    @Bean(initMethod = "start")
    public CartService getCartBean() {
        return new CartService();
    }
}
