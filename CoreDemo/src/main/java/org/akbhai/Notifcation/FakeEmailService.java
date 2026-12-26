package org.akbhai.Notifcation;

import org.akbhai.Notifcation.NotificationService;
public class FakeEmailService implements NotificationService{
    @Override
    public void SendNotification(){
        System.out.println("Dummy Email Send.");
    }
}
