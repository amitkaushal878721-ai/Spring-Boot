package org.akbhai;

import org.springframework.stereotype.Component;

// @Component
public class PaymentService {
    PaymentService(){
        System.out.println("Payment Bean is created");
    }
    public void pay(){
        System.out.println("Payment is done!");
    }
}
