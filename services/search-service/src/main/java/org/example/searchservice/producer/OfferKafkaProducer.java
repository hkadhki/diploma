package org.example.searchservice.producer;

import org.example.searchservice.dto.ResponseSearchDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class OfferKafkaProducer {
    private final KafkaTemplate<String, ResponseSearchDto> kafkaTemplate;

    public OfferKafkaProducer(KafkaTemplate<String, ResponseSearchDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(ResponseSearchDto event) {
        kafkaTemplate.send("offers", event);
    }
}
