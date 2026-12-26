package org.akbhai;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {
    public void Demo(){
        System.out.println("Demo");
    }
//    @Bean(initMethod = "start",destroyMethod = "stop")
//    public CartService cartbean(){
//        return new CartService();
//    }
}
