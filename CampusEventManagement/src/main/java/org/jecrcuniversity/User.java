package org.jecrcuniversity;

import java.util.Scanner;

public class User {
    private String name;
    private int age;

    public User() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        this.name = sc.nextLine();

        System.out.print("Enter your age: ");
        this.age = sc.nextInt();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
