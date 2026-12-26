package org.akbhai.SpringBootCoreDemo2;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService payment;
    OrderService(PaymentService payment){
        this.payment=payment;
        System.out.println("OrderService object created");
    }
    public  void PlaceOrder(){
        payment.pay();
        System.out.println("Order is placed.");
    }
}
