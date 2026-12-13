package com.jecrc.app1;

import org.springframework.stereotype.Component;

import java.util.Scanner;


@Component
public class Operation {

    public void cal(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st value: ");
        int a = sc.nextInt();

        System.out.print("Enter 2st value: ");
        int b = sc.nextInt();

        int sum = a+b;
        System.out.println("Sum: " + sum);
    }
}
