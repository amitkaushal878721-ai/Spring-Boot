package org.akbhai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    private PaymentServic paymentObj;

//    OrderService(PaymentServic payment){
//        paymentObj=payment;
//    }

    public void order(){
        paymentObj.pay();
        System.out.println("Order is done!");
        getOrder();
    }
    public void getOrder(){
        System.out.println("order Details.");
    }
}
