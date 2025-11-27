package oopass3.ChatVideoConsultation;

public class ChatServer {
    public void receiveMessage(String from, String to, String message) {
        System.out.println("Message from " + from + " to " + to + ": " + message);
    }
}
