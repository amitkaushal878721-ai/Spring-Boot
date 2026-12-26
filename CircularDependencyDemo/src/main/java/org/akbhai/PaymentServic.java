package org.akbhai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentServic {

//    @Autowired
//    private OrderService orderObj;

//    PaymentServic(OrderService order){
//        orderObj = order;
//    }

    public void pay(){

        // Not its Resposibility
//        orderObj.getOrder();
        System.out.println("Payment is done!");
    }

}
