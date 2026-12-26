package org.akbhai;

import org.springframework.stereotype.Component;

@Component
public class A {
    B b;
    A(B b){
        this.b=b;
    }

    public void setB(){
        b.setA(this);
    }

//    public void set(B b){
//        this.b=b;
//    }
}
