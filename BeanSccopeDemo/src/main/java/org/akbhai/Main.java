package org.akbhai;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        OrderService order3=new OrderService();
//        OrderService order1 = context.getBean(OrderService.class);
//        OrderService order2 = context.getBean(OrderService.class);
//        System.out.println(order2==order3);
    }
}
