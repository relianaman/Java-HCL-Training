package org.jecrcuniversity.sample;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component
@Lazy(false)
public class A {
    private B b;

//    public A(B b) {
//        this.b = b;
//    }

//    public A() {
//        System.out.println("A created");
//        this.b = new B();
//    }

//    //Implememtation of Lazy
//    public A(@Lazy B b) {
//        this.b = b;
//        System.out.println("Lazy A Created");
//    }
//
//    public void showA() {
//        System.out.println("Inside A");
//        b.showB();
//    }

    //Eager initialisation
    public A() {
//        this.b = b;
        System.out.println("Eager A Created");
    }

    public void showA() {
        System.out.println("Inside A");
//        b.showB();
    }
}
