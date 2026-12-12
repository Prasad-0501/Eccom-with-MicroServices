package com.ecom.order_service.service;

import com.ecom.order_service.Mapper.OrderMapper;
import com.ecom.order_service.cilent.Inventory;
import com.ecom.order_service.dto.InventoryResponse;
import com.ecom.order_service.dto.OrderRequest;
import com.ecom.order_service.dto.OrderResponse;
import com.ecom.order_service.entity.Order;
import com.ecom.order_service.event.OrderPlaceEvent;
import com.ecom.order_service.kafka.OrderEventProducer;
import com.ecom.order_service.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepo orderRepo;
  private final OrderMapper orderMapper;
  private  final Inventory inventory;
  private final OrderEventProducer orderEventProducer;

  public OrderResponse PlaceOrder(OrderRequest request){

      InventoryResponse inStock = inventory.isInStock(request.getSkuCode());

      if(!inStock.isInStock()) throw  new RuntimeException("product is out of stock");

      String temp= UUID.randomUUID().toString();

      Order order = orderMapper.toEntity(request);
      order.setOrderNumber(temp);
      order.setOrderStatus("created");
      orderRepo.save(order);

      OrderPlaceEvent event = new OrderPlaceEvent();
      event.setEventId(UUID.randomUUID().toString());
      event.setOrderId(temp);
      event.setSkuCode(request.getSkuCode());
      event.setQuantity(request.getQuantity());
      event.setEventTime(LocalDateTime.now());

      orderEventProducer.sendOrderEvent(event);

      return orderMapper.toResponse(order);
  }


}
