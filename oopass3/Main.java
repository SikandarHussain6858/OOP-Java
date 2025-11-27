package oopass3;

import oopass3.ChatVideoConsultation.ChatServer;
import oopass3.ChatVideoConsultation.ChatClient;
import oopass3.ChatVideoConsultation.VideoCall;
import oopass3.EmergencyAlertSystem.EmergencyAlert;
import oopass3.EmergencyAlertSystem.NotificationService;
import oopass3.EmergencyAlertSystem.PanicButton;
import oopass3.NotificationandReminder.EmailNotification;
import oopass3.NotificationandReminder.Notifiable;
import oopass3.NotificationandReminder.ReminderService;
import oopass3.NotificationandReminder.SMSNotification;

public class Main {
    public static void main(String[] args) {
        // Notification via email
        System.out.println("=========Notification via email=======\n");
        Notifiable email = new EmailNotification();
        email.sendNotification("This is notification via email", "waqar");
        NotificationService emailService = new NotificationService(email);

        // Notification via SMS
        System.out.println("=========Notification via SMS=======\n");
        Notifiable sms = new SMSNotification();
        sms.sendNotification("This is notification via SMS", "waqar");
        NotificationService smsService = new NotificationService(sms);


        // Emergency Alert
        System.out.println("\n=========Emergency Alert=======\n");
        EmergencyAlert alert = new EmergencyAlert(100.0, smsService);
        alert.processVitals("waqar", 120.5);

        // Panic Button
        System.out.println("\n=========Panic Button=======\n");
        PanicButton button = new PanicButton(emailService);
        button.triggerAlert("Waqar");

        // Chat
        System.out.println("\n=========Chat=======\n");
        ChatServer server = new ChatServer();
        ChatClient doctor = new ChatClient("Dr. Ali Ahmad", server);
        ChatClient patient = new ChatClient("Patient Waqar", server);
        doctor.sendMessage("Patient Waqar", "Hello, how are you feeling?");
        patient.sendMessage("Dr. Ali Ahmad ", "I'm not feeling well today.");

        // Video Call
        System.out.println("\n=========Video Call=======\n");
        VideoCall call = new VideoCall();
        call.startCall("Google Meet");

        // Reminders
        System.out.println("\n=========Reminders=======\n");
        ReminderService reminderService = new ReminderService(email);
        reminderService.sendAppointmentReminder("john@example.com", "2:00 PM");
        reminderService.sendMedicationReminder("john@example.com", "Paracetamol 500mg");
    }
}

