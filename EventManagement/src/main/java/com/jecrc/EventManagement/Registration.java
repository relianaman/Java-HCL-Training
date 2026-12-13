package com.jecrc.EventManagement;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("registration")
public class Registration {

    private boolean registrationEnabled;
    private int maxParticipants;
    private double registrationFee;
    private int discount;
    private String lastRegistrationDate;

    public boolean isRegistrationEnabled() {
        return registrationEnabled;
    }

    public void setRegistrationEnabled(boolean registrationEnabled) {
        this.registrationEnabled = registrationEnabled;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public double getRegistrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(double registrationFee) {
        this.registrationFee = registrationFee;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public String getLastRegistrationDate() {
        return lastRegistrationDate;
    }

    public void setLastRegistrationDate(String lastRegistrationDate) {
        this.lastRegistrationDate = lastRegistrationDate;
    }

    public void displayRegistration() {

        System.out.println("Registration Status : " + (registrationEnabled ? "OPEN" : "CLOSED"));
        System.out.println("Maximum Participants: " + maxParticipants);
        System.out.println("Registration Fee    : " + registrationFee);
        System.out.println("Early Bird Discount : " + discount + "%");
        System.out.println("Last Registration Date: " + lastRegistrationDate);
    }
}
