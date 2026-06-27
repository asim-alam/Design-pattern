package com.example.solid;

// ISP: Small, focused interface. Implementers only need send().
public interface Sender {
    void send(Message message);
}
