package com.example.carrental.event;

import com.example.carrental.config.KafkaConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
public class CarCreatedConsumer {
    private static final Logger log = LoggerFactory.getLogger(CarCreatedConsumer.class);

    private final JsonMapper jsonMapper;

    public CarCreatedConsumer(JsonMapper jsonMapper){
        this.jsonMapper = jsonMapper;
    }

    @KafkaListener(topics = KafkaConfig.CAR_CREATED_TOPIC)
    public void consume(String message){
        CarCreatedEvent event = jsonMapper.readValue(message, CarCreatedEvent.class);

        if(event == null || event.carId() == null || event.carId()<= 0){
            log.warn("Invalid CarCReatedevent: {}", message);
            throw new IllegalArgumentException("Car ID must be positive");
        }
        log.info("Received CarCReatedEvent for car{}: {} {}", event.carId(), event.brand(), event.model());
    }
}
