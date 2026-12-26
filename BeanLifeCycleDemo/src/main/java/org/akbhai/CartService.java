package org.akbhai;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Scope("prototype")
public class CartService implements BeanNameAware, ApplicationContextAware /* implements InitializingBean ,  DisposableBean*/ {
    Map<Integer,String> mp;
    CartService(){
        mp = new HashMap<>();
        System.out.println("Cart object created");
    }
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is : "+name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application contxt name is : "+applicationContext+" !.");
    }
    @PostConstruct
    public void start2() {
        System.out.println("Bean is ready");
        mp.put(1, "Aditya");
        mp.put(2, "rohit");
    }
    @PreDestroy
    public void stop (){
        mp.clear();
        System.out.println("Bean is getting destroyed!");
    }
//    public void start(){
//        System.out.println("Bean is ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"rohit");
//    }
    public String getValue(int key){
        return mp.get(key);
    }

    public void addToCart(){
        System.out.println("Added to cart");
    }

//    public void stop(){
//        mp.clear();
//        System.out.println("Bean is getting destroyed!");
//    }
//    @Override
//    public void destroy() throws Exception {
//        mp.clear();
//        System.out.println("Bean is getting destroyed!");
//    }


//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Bean is ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"rohit");
//    }
}
