package org.akbhai.Notifcation;

public class SMSSevice implements NotificationService {
    @Override
    public void SendNotification(){
        System.out.println("SMS Send.");
    }
}
