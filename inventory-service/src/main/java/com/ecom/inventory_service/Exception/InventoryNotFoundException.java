package com.ecom.inventory_service.Exception;

public class InventoryNotFoundException extends RuntimeException{
		public InventoryNotFoundException(String skuCode) {
			super("Inventory not found for skuCode :"+skuCode);
		}
}