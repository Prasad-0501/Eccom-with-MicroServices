package com.ecom.inventory_service.mapper;

import com.ecom.inventory_service.dto.InventoryRequest;
import com.ecom.inventory_service.dto.InventoryResponse;
import com.ecom.inventory_service.entity.Inventory;
import org.springframework.stereotype.Component;


@Component
public class InventoryMapper {
		public Inventory toEntity(InventoryRequest request) {
		Inventory inventory = new Inventory();
		inventory.setSkuCode(request.getSkuCode());
		inventory.setQuantity(request.getQuantity());
		return inventory;
		}

		public InventoryResponse toresponse(Inventory inventory) {
			return new InventoryResponse(
					inventory.getSkuCode(),
					inventory.getQuantity()>0,
					inventory.getQuantity());
		}
}