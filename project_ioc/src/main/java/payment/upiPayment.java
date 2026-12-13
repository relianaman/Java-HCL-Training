package payment;

import org.springframework.stereotype.Component;

@Component
public class upiPayment {

    public void pay() {
        System.out.println("Paid by UPI");
    }
}
