package org.akbhai;

import org.springframework.beans.factory.BeanCreationException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

// @Component("User Bean")
public class UserService implements BeanNameAware , ApplicationContextAware {
    UserService(){
        System.out.println("User Bean is created");
    }
    @Override
    public void setBeanName(String name){
        System.out.println(name);
    }
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeanCreationException{
        System.out.println("Application contxt name is : "+applicationContext+" .");
    }
}
