package oopass3.NotificationandReminder;

public interface Notifiable {

    void sendNotification(String message, String recipient);
    void notify(String message, String recipient);

} 
