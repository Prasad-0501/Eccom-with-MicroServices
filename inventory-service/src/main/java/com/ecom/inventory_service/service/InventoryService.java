package com.ecom.inventory_service.service;

import com.ecom.inventory_service.Exception.InventoryNotFoundException;
import com.ecom.inventory_service.dto.InventoryRequest;
import com.ecom.inventory_service.dto.InventoryResponse;
import com.ecom.inventory_service.entity.Inventory;
import com.ecom.inventory_service.entity.ProcessOrder;
import com.ecom.inventory_service.event.OrderPlaceEvent;
import com.ecom.inventory_service.mapper.InventoryMapper;
import com.ecom.inventory_service.repo.InventoryRepo;
import com.ecom.inventory_service.repo.ProcessOrderRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryService {
private final InventoryRepo inventoryRepo;
private final InventoryMapper inventoryMapper;
private final ProcessOrderRepo processOrderRepo;

public InventoryResponse check(String skuCode){
    Inventory inventory = inventoryRepo.findBySkuCode(skuCode).orElseThrow(()-> new InventoryNotFoundException("not ava"));

    return inventoryMapper.toresponse(inventory);
}

public void addInventory(InventoryRequest inventoryRequest){
    Inventory entity = inventoryMapper.toEntity(inventoryRequest);
    inventoryRepo.save(entity);

}


@Transactional
    public void updateStock(OrderPlaceEvent event) {

    if(processOrderRepo.existsByOrderId(event.getOrderId())){
        return;
    }

         Inventory inventory = inventoryRepo.findBySkuCode(event.getSkuCode()).orElseThrow(() -> new InventoryNotFoundException(event.getSkuCode()));
        Integer availableQuantity = inventory.getQuantity();
        Integer orderedQuantity = event.getQuantity();
        if (availableQuantity < orderedQuantity) {
            throw new RuntimeException("Insufficient stock for this skuCode");

        }
        inventory.setQuantity(availableQuantity - orderedQuantity);
        inventoryRepo.save(inventory);


    ProcessOrder processOrder = new ProcessOrder();
    processOrder.setOrderId(event.getOrderId());
    processOrder.setProcessAt(LocalDateTime.now());
     processOrderRepo.save(processOrder);

    }

}
