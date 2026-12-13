package com.jecrc.app;

import org.springframework.stereotype.Component;

@Component
public class Alien {

    private final Desktop dtp;
    private final Laptop lep;

    public Alien(Desktop dtp, Laptop lep) {
        this.dtp = dtp;
        this.lep = lep;
    }

    public void show() {
        System.out.println("Hello from Alien");

        dtp.show1();
        lep.show2();
    }
}
