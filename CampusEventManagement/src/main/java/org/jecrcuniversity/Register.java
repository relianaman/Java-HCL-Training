package org.jecrcuniversity;

import org.jecrcuniversity.notification.notificationService;
import org.springframework.stereotype.Component;

public class Register {
    private notificationService service;

    public Register(notificationService service) {
        this.service = service;
    }

    public void registerService() {
        service.send();
        System.out.println("Registration Successful");
    }
}
