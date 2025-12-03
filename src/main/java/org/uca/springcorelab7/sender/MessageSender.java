package org.uca.springcorelab7.sender;

public interface MessageSender {
    void send(String to, String message, String notificationId);
    String getChannelType();
}