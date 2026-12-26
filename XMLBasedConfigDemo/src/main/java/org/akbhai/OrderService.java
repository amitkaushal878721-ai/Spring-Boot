package org.akbhai;

import org.akbhai.Payment.PaymentService;

public class OrderService {
    PaymentService payment;
    OrderService (PaymentService payment){
        this.payment=payment;
        System.out.println("OrderService object created");
    }
    public void OrderPlaced(){
        payment.pay();
        System.out.println("Order placed!");
    }
}
