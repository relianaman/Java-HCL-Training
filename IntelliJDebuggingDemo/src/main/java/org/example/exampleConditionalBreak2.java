package org.example;

// find any number in array
public class exampleConditionalBreak2 {
    static void main() {

        int[] number = {10, 20, 30 ,40, 50};

        for(int i=0; i<number.length; i++) {
            int current = number[i];

            if(current == 40) {
                System.out.println("Current number " + current);
            }
            else {
                System.out.println("Checking: " + current);
            }
        }
    }
}
