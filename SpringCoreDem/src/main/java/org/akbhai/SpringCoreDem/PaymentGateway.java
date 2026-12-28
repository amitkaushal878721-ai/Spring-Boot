package org.akbhai.SpringCoreDem;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private PaymentProperties pp;

    PaymentGateway(PaymentProperties pp) {
        this.pp = pp;
    }

    public String getPaymentType() {
        return pp.getType();
    }
    public int getPaumentRetryCount(){
        return pp.getRetryCount();
    }
    public Boolean getPaymentStatus(){
        return pp.getEnabled();
    }
    public int getPaymentTimeout(){
        return pp.getTimeout();
    }

    public void print(){
        System.out.println(getPaymentType());
        System.out.println(getPaymentStatus());
        System.out.println(getPaymentTimeout());
        System.out.println(getPaumentRetryCount());
    }

//    @Value("${PaymentGateway.type:UPI}")
//    private String type;
//    @Value("${PaymentGateway.retryCount}")
//    private int retryCout;

//    public PaymentGateway(@Value("${PaymentGateway.type}") String type, @Value("${PaymentGateway.retryCount}") int retryCout) {
//        this.type = type;
//        this.retryCout = retryCout;
//    }

//    public String getType() {
//        return type;
//    }
//
//    public int getRetryCout() {
//        return retryCout;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public void setRetryCout(int retryCout) {
//        this.retryCout = retryCout;
//    }
}
