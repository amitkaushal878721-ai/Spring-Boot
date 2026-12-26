package org.akbhai;

import org.akbhai.payment.CardService;
import org.akbhai.payment.PaymentServic;
import org.akbhai.payment.user;
import org.akbhai2.CartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class); // context = IOC container ke inherited class AnnConAppCon ka object
        OrderService o = context.getBean(OrderService.class);
        o.order();
//        PaymentServic p = context.getBean(PaymentServic.class);
//        p.pay();
//        CartService c=new CartService(); // Normally dependency class
//        c.AddToCart(); // Normal dependency method calling

//        user user1=context.getBean(user.class);
//        System.out.println("User age = "+user1.getName());
//
//        CartService cart = context.getBean(CartService.class);
//        cart.AddToCart();
//
//        PaymentServic payment=context.getBean(PaymentServic.class);
//        payment.pay();
    }
}