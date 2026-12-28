package org.akbhai.SpringCoreDem;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringCoreDemApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringCoreDemApplication.class, args);

//		PaymentGateway payment = context.getBean(PaymentGateway.class);
//		payment.print();

//		payment.setType("UPI");
//		payment.setRetryCout(1);
//		System.out.println(payment.getType());
//		System.out.println(payment.getRetryCout());


	}

}
