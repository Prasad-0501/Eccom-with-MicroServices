package com.ecom.inventory_service;

import com.ecom.inventory_service.event.OrderPlaceEvent;
import com.ecom.inventory_service.service.InventoryService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.kafka.annotation.KafkaListener;


@Data
@AllArgsConstructor
public class consumer {

    private final InventoryService inventoryService;

    @KafkaListener(topics = "order-event",groupId = "inventory-group")
    public void consume(OrderPlaceEvent event){
        inventoryService.updateStock(event);
    }

}
