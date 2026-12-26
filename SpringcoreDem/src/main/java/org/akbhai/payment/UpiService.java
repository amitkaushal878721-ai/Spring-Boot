package org.akbhai.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Qualifier("UPI")
//@Component
@Primary
public class UpiService implements  PaymentServic{
     public void pay(){
        System.out.println("Upi payment is done!");
    }
}
