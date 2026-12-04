package com.example.carrental.event;

import com.example.carrental.config.KafkaConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
public class CarCreatedProducer {

    private static final Logger log = LoggerFactory.getLogger(CarCreatedProducer.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    public CarCreatedProducer(KafkaTemplate<String, String> kafkaTemplate, JsonMapper jsonMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.jsonMapper = jsonMapper;
    }

    public void publish(CarCreatedEvent event) {
        try {
            String json = jsonMapper.writeValueAsString(event);

            kafkaTemplate.send(KafkaConfig.CAR_CREATED_TOPIC, event.carId().toString(), json)
                    .whenComplete((result, error) -> {
                        if (error == null) {
                            log.info("Published CarCreatedEvent for car {}", event.carId());
                        } else {
                            log.error("Could not publish CarCreatedEvent for car {}", event.carId(), error);
                        }
                    });
        } catch (RuntimeException error) {
            log.error("Could not publish CarCreatedEvent for car {}", event.carId(), error);
        }
    }
}