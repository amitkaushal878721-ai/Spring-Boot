package org.akbhai;

public class OrderService {
    private PaymentService payment;
    OrderService(PaymentService payment){
        this.payment=payment;
    }
    public void order(){
        payment.pay();
        System.out.println("Order is done!");
    }
}
