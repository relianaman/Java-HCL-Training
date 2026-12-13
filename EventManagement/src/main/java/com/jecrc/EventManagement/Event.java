package com.jecrc.EventManagement;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("event")
public class Event {

    private String eventName;
    private String eventCategory;
    private String eventVenue;
    private String eventDate;
    private String eventOrganizer;

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventCategory() {
        return eventCategory;
    }

    public void setEventCategory(String eventCategory) {
        this.eventCategory = eventCategory;
    }

    public String getEventVenue() {
        return eventVenue;
    }

    public void setEventVenue(String eventVenue) {
        this.eventVenue = eventVenue;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventOrganizer() {
        return eventOrganizer;
    }

    public void setEventOrganizer(String eventOrganizer) {
        this.eventOrganizer = eventOrganizer;
    }

    public void displayEvent() {
        System.out.println("Event Name      : " + eventName);
        System.out.println("Event Category  : " + eventCategory);
        System.out.println("Event Venue     : " + eventVenue);
        System.out.println("Event Date      : " + eventDate);
        System.out.println("Event Organizer : " + eventOrganizer);
    }
}
