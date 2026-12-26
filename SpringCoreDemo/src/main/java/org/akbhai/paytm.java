package org.akbhai;

public class paytm implements PaymentService{
    @Override
    public void pay(){
        System.out.println("Payment done by Paytm.");
    }
}
