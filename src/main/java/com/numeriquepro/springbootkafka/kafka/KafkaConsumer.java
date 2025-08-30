package com.numeriquepro.springbootkafka.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);

    // Cette methode sera appelee chaque fois qu'un message est publie sur le topic "numeriquepro_topic"
    @KafkaListener(topics = "numeriquepro_topic", groupId = "myGroup")
    public void consume(String message) {
        LOGGER.info(String.format("Message received : %s", message));
        System.out.println("Consumed message: " + message);
    }
}
