package org.jecrcf;

import org.jecrcf.payment.cardPayment;
import org.jecrcf.payment.paymentService;
import org.jecrcf.payment.upiPayment;
import org.jecrcuniversity.cartService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.print.attribute.standard.OrientationRequested;

@Configuration
@ComponentScan("org.jecrcf")
public class AppConfig {
    @Bean
    public User createUser() {
        return new User("Naman", 22);
    }

    @Bean
    public cartService createCartService() {
        return new cartService();
    }

    @Primary
    @Bean
    @Qualifier("cp")
    public paymentService createPayment() {
        return new cardPayment();
    }

    @Bean
    @Qualifier("upi")
    paymentService createUPIPayment() {
        return new upiPayment();
    }

    @Bean
    public OrderService createOrderService(@Qualifier("upi") paymentService service) {
//        OrderService order = new OrderService(service);
        return new OrderService(service);
    }


}
