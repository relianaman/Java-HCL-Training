package org.jecrcuniversity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {
    static void main() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Scanner sc = new Scanner(System.in);
        System.out.print("Do you want to Register(Y for Yes/N for No): ");
        char c = sc.next().charAt(0);

        if(c == 'Y' || c == 'y') {
            User user = context.getBean(User.class);
            System.out.println("Name: " + user.getName());
            System.out.println("Age: " + user.getAge());

            Event event = context.getBean(Event.class);
            System.out.println("Event: " + event.getName());

            Register reg = context.getBean(Register.class);
            reg.registerService();
        }
        else if (c == 'N' || c == 'n'){
            System.out.println("Bye");
        }
        else {
            System.out.println("Invalid operation");
        }
    }
}
