package org.jecrcuniversity.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class emailNotification implements notificationService{
    public void send() {
        System.out.println("Message sent by Email");
    }
}
