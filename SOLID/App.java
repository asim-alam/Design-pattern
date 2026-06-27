package com.example.solid;

public class App {
    public static void main(String[] args) {
        Message message = new Message("user@example.com", "SOLID in tiny Java!");
        new NotificationService(new EmailSender()).notify(message);
        new NotificationService(new SmsSender()).notify(message);
    }
}
