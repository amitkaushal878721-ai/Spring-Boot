package org.akbhai;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentmethod =new googlepay();
        OrderService order = new OrderService(paymentmethod);
        order.order();
    }
}