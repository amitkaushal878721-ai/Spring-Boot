package org.akbhai;

import jdk.jfr.Label;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Lazy
public class PaymentService {
    private OrderService o;
    PaymentService(OrderService o){
        System.out.println("Payment service object created.");
        this.o=o;
    }
    public void pay(){
        System.out.println("Payment successfully");
    }
}
