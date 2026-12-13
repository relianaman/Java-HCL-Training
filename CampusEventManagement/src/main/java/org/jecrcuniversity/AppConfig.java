package org.jecrcuniversity;

import org.jecrcuniversity.notification.notificationService;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.util.Scanner;

@Configurable
@ComponentScan("org.jecrcuniversity")
public class AppConfig {
    @Bean
    public User createUser() {
        return new User();
    }

    @Bean
    public Event createEvent() {
        return new Event();
    }

    @Bean
    public Register createRegister(notificationService service) {
        return new Register(service);
    }

}
