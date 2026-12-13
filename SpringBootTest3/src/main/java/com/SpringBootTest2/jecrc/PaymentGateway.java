package com.SpringBootTest2.jecrc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    //Method 2. Autowiring
//    @Value("${PaymentGateway.type:RazorPay}")
//    private String type;
//    @Value("${PaymentGateway.retryCount}")
//    private int retryCount;

    //Method 1. Constructor
//    public PaymentGateway(@Value("${PaymentGateway.type}") String type,
//                          @Value("${PaymentGateway.retryCount}") int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }

    private PaymentProperty paymentProperty;

    public PaymentGateway(PaymentProperty paymentProperty) {
        this.paymentProperty = paymentProperty;
    }

    public String getType() {
        return paymentProperty.getType();
    }

    public int getRetryCount() {
        return paymentProperty.getRetryCount();
    }

    public boolean isEnabled() {
        return paymentProperty.isEnabled();
    }

    public int getTimeout() {
        return paymentProperty.getTimeout();
    }

    public void print() {
        System.out.println("Payment Type: " + getType());
        System.out.println("Retry Count: " + getRetryCount());
        System.out.println("Enabled: " + isEnabled());
        System.out.println("Timeout: " + getTimeout());
    }
}
