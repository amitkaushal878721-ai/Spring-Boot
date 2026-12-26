package org.akbhai;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean
    public OrderService m1(){
        return new OrderService();
    }
    @Bean
    public OrderService m2(){
        return new OrderService();
    }
}
