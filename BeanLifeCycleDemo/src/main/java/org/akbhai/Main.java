package org.akbhai;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ConfigurationBeanNameGenerator;

public class Main {
    static void main() {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        OrderService order1 = context.getBean(OrderService.class);
//        order1.OrderPlaced();
//        AppConfig config1 = context.getBean(AppConfig.class);
//        config1.Demo();

//        CartService cart1 = context.getBean(CartService.class);
//        System.out.println(cart1.getValue(1));
//
//    context.close();
    }
}
