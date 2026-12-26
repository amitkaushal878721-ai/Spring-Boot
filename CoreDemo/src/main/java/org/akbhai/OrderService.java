package org.akbhai;

import org.akbhai.Notifcation.EmailService;
import org.akbhai.Notifcation.NotificationService;
import org.akbhai.Notifcation.PopUpNotificationService;

public class OrderService {

    NotificationService Notification;

    public OrderService (NotificationService Notification){
        this.Notification = Notification;
    }

    public void placeorder(){
        System.out.println("Order Placed");
        Notification.SendNotification();
    }
}
