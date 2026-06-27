package com.example.solid;

// LSP: EmailSender can replace any Sender without breaking NotificationService.
public class EmailSender implements Sender {
    public void send(Message message) {
        System.out.println("Email to " + message.to() + ": " + message.body());
    }
}
