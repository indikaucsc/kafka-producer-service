// com.example.producer.MessageController
package com.example.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class MessageController {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.kafka.topic}")
    private String topic;

    @PostMapping("/send")
    public String send(@RequestParam String msg,
                       @RequestParam(required = false) String key) {
        kafkaTemplate.send(topic, key, msg);
        return "Sent: " + msg + (key != null ? (" (key=" + key + ")") : "");
    }
}
