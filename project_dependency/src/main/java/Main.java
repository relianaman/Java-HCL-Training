import Notification.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;

public class Main {
    static void main() {
        System.out.println("Hello");

//        orderService obj1 = new orderService();
//        obj1.orderNow();

        Notification notification = new emailNotification();
        orderService obj = new orderService(notification);
        obj.orderNow();
    }

}
