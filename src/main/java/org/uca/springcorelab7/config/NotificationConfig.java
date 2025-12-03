package org.uca.springcorelab7.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class NotificationConfig {

    @Bean
    public List<String> activeChannels() {
        return List.of("email", "sms");  // change here to enable/disable channels
        // return List.of("email", "sms", "push");
    }
}