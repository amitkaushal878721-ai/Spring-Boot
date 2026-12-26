package org.akbhai.Payment;

public class CardPaymentService implements PaymentService{

    @Override
    public void pay(){
        System.out.println("Payment is done by Card!");
    }
}
