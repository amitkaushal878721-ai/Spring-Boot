package org.akbhai;

import org.akbhai.payment.PaymentServic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component  // it tells springboot to handle this class
public class OrderService {
//    @Autowired
    private PaymentServic payment;  // Can be change by custructor

//    @Autowired
    public OrderService (PaymentServic payment){
        this.payment=payment;
    }

//    @Autowired
    public void setPayment(PaymentServic payment){
        this.payment=payment;
    }

    public void order(){
        payment.pay();
        System.out.println("order class worked");
    }
}
