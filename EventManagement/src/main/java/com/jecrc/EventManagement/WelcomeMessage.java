package com.jecrc.EventManagement;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WelcomeMessage implements CommandLineRunner {

    private College college;
    private Event event;
    private Registration registration;

    public WelcomeMessage(College college, Event event, Registration registration) {
        this.college = college;
        this.event = event;
        this.registration = registration;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println();
        college.displayCollege();
        System.out.println();
        event.displayEvent();
        System.out.println();
        registration.displayRegistration();
        System.out.println();
    }
}
