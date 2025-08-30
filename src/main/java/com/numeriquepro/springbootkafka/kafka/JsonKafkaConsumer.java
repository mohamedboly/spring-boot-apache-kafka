package com.numeriquepro.springbootkafka.kafka;

import com.numeriquepro.springbootkafka.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsumer.class);

    // Cette methode sera appelee chaque fois qu'un message est publie sur le topic "numeriquepro_topic"
    @KafkaListener(topics = "numeriquepro_jsontopic", groupId = "myGroup")
    public void consume(User user) {
        LOGGER.info(String.format("Json message received : %s", user.toString()));
    }
}
