package oopass3.NotificationandReminder;

public class EmailNotification implements Notifiable {
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Sending email to " + recipient + ": " + message);
    }

    @Override
    public void notify(String message, String recipient) {
        sendNotification(message, recipient);
    }
}
