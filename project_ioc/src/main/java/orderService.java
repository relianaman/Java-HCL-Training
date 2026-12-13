import org.springframework.beans.factory.annotation.Qualifier;
import payment.paymentService;

public class orderService {

    private paymentService paymentservice;

    public orderService(paymentService paymentservice)  {
        this.paymentservice = paymentservice;
    }

    public void placeOrder() {


        System.out.println("Order Placed...");
    }
}
