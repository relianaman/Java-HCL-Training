package org.example;

public class exampleWatchVar2 {
    static void main() {

        int p = 10;
        int q = 20;
        int r = 30;


        if (p > q && p > r) {
            System.out.println(p + " is the greatest number");
        }
        else if (q > p && q > r) {
            System.out.println(q + " is the greatest number");
        }
        else {
            System.out.println(r + " is the greatest number");
        }
    }
}
