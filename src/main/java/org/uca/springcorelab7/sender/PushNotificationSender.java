package org.uca.springcorelab7.sender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("push")
public class PushNotificationSender implements MessageSender {

    @Override
    public void send(String to, String message, String notificationId) {
        System.out.printf("[PUSH]    ID: %s | To: %s | Message: %s%n", notificationId, to, message);
    }

    @Override
    public String getChannelType() {
        return "push";
    }
}