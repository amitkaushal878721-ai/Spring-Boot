package org.akbhai.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Primary
//@Qualifier("CP")
public class CardService implements PaymentServic{
    public void pay(){
        System.out.println("Card payment is done!");
    }
}
