package org.jecrcuniversity.notification;

import org.springframework.stereotype.Component;

@Component
public class smsNotification implements notificationService {
    public void send() {
        System.out.println("Message sent by SMS");
    }
}
