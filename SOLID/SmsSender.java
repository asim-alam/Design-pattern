package com.example.solid;

// OCP: New sender added without changing NotificationService.
// LSP: SmsSender can also replace any Sender.
public class SmsSender implements Sender {
    public void send(Message message) {
        System.out.println("SMS to " + message.to() + ": " + message.body());
    }
}
