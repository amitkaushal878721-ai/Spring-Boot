package org.akbhai;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component
@Scope("singleton")
public class OrderService {

    OrderService(){
        System.out.println("Orderservice object1 created");
    }
    public void OrderPlaced(){
        System.out.println("Order Placed!");
    }
}
