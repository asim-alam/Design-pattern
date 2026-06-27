package com.example.solid;

// SRP: Message only represents notification data.
public record Message(String to, String body) {}
