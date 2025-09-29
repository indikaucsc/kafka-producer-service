// com.example.producer.KafkaConfig
package com.example.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    NewTopic helloTopic(@Value("${app.kafka.topic}") String topic) {
        return new NewTopic(topic, 1, (short) 1);
    }
}

