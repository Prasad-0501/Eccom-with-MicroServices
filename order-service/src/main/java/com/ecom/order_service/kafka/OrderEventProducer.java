package com.ecom.order_service.kafka;

import com.ecom.order_service.event.OrderPlaceEvent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

    private final KafkaTemplate<String, OrderPlaceEvent> kafkaTemplate;


    public OrderEventProducer(KafkaTemplate<String, OrderPlaceEvent> kafkaTemplate) {
        this.kafkaTemplate =kafkaTemplate;
    }

    public void sendOrderEvent(OrderPlaceEvent event){
        kafkaTemplate.send("order-event",event.getOrderId().toString(),event);
    }

}
