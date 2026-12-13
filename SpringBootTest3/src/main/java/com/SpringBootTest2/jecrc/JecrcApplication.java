package com.SpringBootTest2.jecrc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JecrcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(JecrcApplication.class, args);

//		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);

//		//1. set values using Bean object
//		paymentGateway.setType("PAYTM");
//		paymentGateway.setRetryCount(5);

//		//2. get values using Bean object
//		System.out.println("Payment Type: " + paymentGateway.getType());
//		System.out.println("Retry Count: " + paymentGateway.getRetryCount());

//		//3. through Payment Properties
//		System.out.println("Payment Type: " + paymentGateway.getType());
//		System.out.println("Retry Count: " + paymentGateway.getRetryCount());
//		System.out.println("Enabled: " + paymentGateway.isEnabled());
//		System.out.println("Timeout: " + paymentGateway.getTimeout());
//		paymentGateway.print();


	}

}
