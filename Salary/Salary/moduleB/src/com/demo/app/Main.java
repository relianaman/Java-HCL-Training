package com.demo.app;

import java.util.concurrent.ExecutionException;

import com.demo.service.Salary;

public class Main {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        
        Salary obj = new Salary();

        obj.salary();
        
    }
}
