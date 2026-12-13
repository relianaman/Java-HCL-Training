package com.step1;

import java.util.Scanner;

public class Calculate {

    public void cal(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st value: ");
        int a = sc.nextInt();

        System.out.print("Enter 2st value: ");
        int b = sc.nextInt();

        System.out.println();
        System.out.println("Sum: " + (a+b));
        System.out.println("Difference: " + (a-b));
        System.out.println("Multiply: " + (a*b));
        System.out.println("Divide: " + (a/b));
        System.out.println("Remainder: " + (a%b));

    }
}
