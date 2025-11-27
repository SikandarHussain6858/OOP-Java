package oopass3.NotificationandReminder;

public class SMSNotification implements Notifiable {
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }

    @Override
    public void notify(String message, String recipient) {
        sendNotification(message, recipient);
    }
}
