package com.example.solid;

public class NotificationService {
    private final Sender sender;

    // DIP: Depends on Sender abstraction, not EmailSender/SmsSender concrete classes.
    public NotificationService(Sender sender) {
        this.sender = sender;
    }

    // SRP: This service only coordinates sending a notification.
    public void notify(Message message) {
        sender.send(message);
    }
}
