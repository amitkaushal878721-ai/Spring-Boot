package org.akbhai;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.beans.Beans;

public class Main {
    static void main() {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("AppConfig.xml");

        // get bean by id/name
//        OrderService order1=(OrderService) context.getBean("orderBean1");
//        order1.OrderPlaced();

        // get bean by type But it ails when many beans are in class
//        OrderService order1 = context.getBean((OrderService.class));
//        order1.OrderPlaced();

//        OrderService order1 = context.getBean("orderBean1" ,(OrderService.class));
//        order1.OrderPlaced();

//        PaymentService payment1=context.getBean(("PaymentBean1"),PaymentService.class);
//        payment1.pay();

//        OrderService order1 = context.getBean("OrderServiceBean" ,(OrderService.class) );
//        order1.OrderPlaced();

//        UserService user1 = context.getBean("UserBean",UserService.class);
//        String user=user1.getName(1);
//        System.out.println(user);

        UserService user = context.getBean("userService",UserService.class);

        context.close();
    }
}
