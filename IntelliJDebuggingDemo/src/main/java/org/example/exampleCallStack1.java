package org.example;

public class exampleCallStack1 {

    static void displayMessage() {
        System.out.println("Hello from displayMessage");
        System.out.println("Java Debugging");
    }

    static void main() {
        System.out.println("Program Started");
        displayMessage();
        System.out.println("Program Ended");
    }
}

