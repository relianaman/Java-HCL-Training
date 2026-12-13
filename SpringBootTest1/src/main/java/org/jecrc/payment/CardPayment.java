package org.jecrc.payment;

import org.springframework.stereotype.Component;

@Component
public class CardPayment implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Paid by Card");
    }
}
