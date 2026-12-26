package org.akbhai.Notifcation;

public class EmailService implements NotificationService {
    @Override
    public void SendNotification(){
        System.out.println("Email is Send.");
    }
}
