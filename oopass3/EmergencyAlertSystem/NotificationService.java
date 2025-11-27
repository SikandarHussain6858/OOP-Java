package oopass3.EmergencyAlertSystem;

import oopass3.NotificationandReminder.Notifiable;

public class NotificationService {
    private Notifiable notifier;
    public NotificationService(Notifiable notifier) {
        this.notifier = notifier;
    }
    public void alert(String message,String recipient) {
        notifier.notify(message,recipient);

    }

}
