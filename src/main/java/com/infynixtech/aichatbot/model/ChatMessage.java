package com.infynixtech.aichatbot.model;

/**
 * Represents an incoming chat message from the user.
 * Demonstrates the OOP principle of Encapsulation.
 */
public class ChatMessage {
    private String message;
    private String sender;
    private long timestamp;

    // Default Constructor (needed for Jackson serialization)
    public ChatMessage() {
        this.timestamp = System.currentTimeMillis();
    }

    public ChatMessage(String message, String sender) {
        this.message = message;
        this.sender = sender;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
