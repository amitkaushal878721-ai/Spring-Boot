package org.akbhai;

import org.akbhai.Notifcation.EmailService;
import org.akbhai.Notifcation.FakeEmailService;
import org.akbhai.Notifcation.NotificationService;
import org.akbhai.Notifcation.SMSSevice;

import javax.lang.model.SourceVersion;

public class Main {
    public static void main(String[] args) {
        NotificationService notification = new FakeEmailService();
        OrderService order1= new OrderService(notification);
        order1.placeorder();
    }
}