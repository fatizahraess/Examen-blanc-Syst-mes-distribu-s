package net.essadiki.ordercommand.handlers;

import net.essadiki.common.events.OrderCreatedEvent;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ProcessingGroup("order-kafka-group")
public class OrderKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderKafkaPublisher(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper) {

        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) throws Exception {

        String message = objectMapper.writeValueAsString(
                Map.of(
                        "orderId", event.id(),
                        "total", event.total()
                )
        );

        kafkaTemplate.send(
                "orders-events",
                event.id(),
                message
        ).get();
    }
}