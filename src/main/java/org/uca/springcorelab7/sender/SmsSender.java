package org.uca.springcorelab7.sender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("sms")
public class SmsSender implements MessageSender {

    @Override
    public void send(String to, String message, String notificationId) {
        System.out.printf("[SMS]     ID: %s | To: %s | Message: %s%n", notificationId, to, message);
    }

    @Override
    public String getChannelType() {
        return "sms";
    }
}