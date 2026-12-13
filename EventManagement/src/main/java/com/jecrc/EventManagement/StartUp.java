package com.jecrc.EventManagement;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("college")
public class StartUp implements ApplicationRunner {


    private String academicYear;

    private Event event;
    private Registration registration;

    public StartUp(Event event, Registration registration) {
        this.event = event;
        this.registration = registration;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("Academic Year: " + academicYear);
        System.out.println("Total Participant Capacity: " + registration.getMaxParticipants());
        System.out.println("Registration Fee: " + registration.getRegistrationFee());
        System.out.println("Discount Percentage: " + registration.getDiscount() + "%");
        System.out.println("Event Organizer: " + event.getEventOrganizer());
    }
}
