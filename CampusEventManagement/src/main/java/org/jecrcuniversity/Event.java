package org.jecrcuniversity;

import java.util.Scanner;

public class Event {
    private String name;

    public Event() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the event name: ");
        this.name = sc.next();
    }

    public String getName() {
        return name;
    }
}
