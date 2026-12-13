package payment;

import org.springframework.stereotype.Component;

@Component
public class cardPayment {

    public void pay() {
        System.out.println("Paid by Card");
    }
}
