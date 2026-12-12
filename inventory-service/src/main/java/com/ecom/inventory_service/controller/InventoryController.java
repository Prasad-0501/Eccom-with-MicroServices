package com.ecom.inventory_service.controller;

import com.ecom.inventory_service.dto.InventoryRequest;
import com.ecom.inventory_service.dto.InventoryResponse;
import com.ecom.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {

private final InventoryService inventoryService;

@GetMapping("/{skuCode}")
    public ResponseEntity<InventoryResponse> isInStock(@PathVariable String skuCode){
    return ResponseEntity.status(HttpStatus.OK).body(inventoryService.check(skuCode));

}

@PostMapping
    public  ResponseEntity<String> addInventory(@RequestBody  InventoryRequest inventoryRequest){
            inventoryService.addInventory(inventoryRequest);
            return ResponseEntity.ok("added");
}
}
