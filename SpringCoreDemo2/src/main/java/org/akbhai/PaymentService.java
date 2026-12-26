package org.akbhai;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    PaymentService(){
        System.out.println("PaymentService object is created");
    }
    public void pay(){
        System.out.println("Payment is done");
    }
}
