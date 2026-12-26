package org.akbhai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// @Component
public class OrderService {
//    @Autowired
    PaymentService payment ;
    OrderService(PaymentService payment){
        System.out.println("OrderService object created.");
        this.payment=payment;
    }
    public void OrderPlaced(){
        payment.pay();
        System.out.println("Order palced.");
    }
}
