package org.example;

public class exampleCallStack2 {

    static void methodC() {
        System.out.println("I am inside Method C");
    }

    static void methodB() {
        methodC();
    }

    static void methodA() {
        methodB();
    }

    static void main() {
        System.out.println("Program Started");
        methodA();
        System.out.println("Program Ended");
    }
}

