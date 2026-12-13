package org.jecrc.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UPIPayment implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Paid by UPI...");
    }
}
