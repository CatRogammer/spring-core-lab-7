package org.uca.springcorelab7.service;

import org.uca.springcorelab7.sender.MessageSender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final Map<String, MessageSender> senders;
    private final List<String> activeChannels;
    private final NotificationIdGenerator idGenerator; // prototype bean

    public NotificationService(
            List<MessageSender> allSenders,
            List<String> activeChannels,
            NotificationIdGenerator idGenerator) {

        this.activeChannels = activeChannels;
        this.idGenerator = idGenerator;

        this.senders = allSenders.stream()
                .collect(Collectors.toMap(
                        s -> s.getClass().getAnnotation(Qualifier.class).value(),
                        Function.identity()));
    }

    private String generateId() {
        return idGenerator.getId();
    }

    public void send(String channel, String to, String message) {
        String notificationId = generateId();
        MessageSender sender = senders.get(channel);
        if (sender != null && activeChannels.contains(channel)) {
            sender.send(to, message, notificationId);
        } else {
            System.out.printf("Channel %s is not active or unknown%n", channel);
        }
    }

    public void sendToAll(String to, String message) {
        String notificationId = generateId();
        activeChannels.forEach(channel -> {
            MessageSender sender = senders.get(channel);
            if (sender != null) {
                sender.send(to, message, notificationId);
            }
        });
    }
}