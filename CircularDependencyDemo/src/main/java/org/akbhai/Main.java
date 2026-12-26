package org.akbhai;

import org.akbhai.simple.A;
import org.akbhai.simple.B;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService Orderbean = context.getBean(OrderService.class);
        Orderbean.order();

//        A a=new A(); // Stack OverFlow
//        a.m1();
    }
}
