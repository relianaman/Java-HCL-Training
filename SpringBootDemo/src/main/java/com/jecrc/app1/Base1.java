package com.jecrc.app1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Base1 {

    @Autowired
    Operation op;

    public void show() {
        System.out.println("Hello from Base1");

        op.cal();
    }
}