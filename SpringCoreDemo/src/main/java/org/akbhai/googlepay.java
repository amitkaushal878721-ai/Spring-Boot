package org.akbhai;

public class googlepay implements PaymentService{
    @Override
   public void pay(){
        System.out.println("Payment done by google pay.");
    }
}
