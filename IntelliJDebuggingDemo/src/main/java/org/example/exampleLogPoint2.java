package org.example;

public class exampleLogPoint2 {
    static void main() {
        int[] number = {10, 20, 30};
        int total = 0;

        for(int i=0; i< number.length; i++) {
            total = total + number[i];
            System.out.println("Current total: " + total);
        }

        System.out.println("Final total: " + total);
    }
}
