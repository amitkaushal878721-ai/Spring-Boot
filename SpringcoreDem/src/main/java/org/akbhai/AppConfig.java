package org.akbhai;

import org.akbhai.payment.CardService;
import org.akbhai.payment.PaymentServic;
import org.akbhai.payment.UpiService;
import org.akbhai.payment.user;
import org.akbhai2.CartService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration  // tell that this class will configure
@ComponentScan("org.akbhai") // scan component class in given package

public class AppConfig {
    @Bean
    public user CreateUser(){
        return new user(18,"AK");
    }

    @Bean
    public CartService CreateCartService(){
        return new CartService();
    }

//    @Primary
    @Bean
    @Qualifier
    public PaymentServic CreateCardService(){
        return new CardService();
    }
    @Bean
//    @Primary
    @Qualifier
    public PaymentServic createUpiService(){
        return new UpiService();
    }
    @Bean
    public OrderService createOrder(@Qualifier("createUpiService")PaymentServic payment){
        return new OrderService(payment);
    }
}
