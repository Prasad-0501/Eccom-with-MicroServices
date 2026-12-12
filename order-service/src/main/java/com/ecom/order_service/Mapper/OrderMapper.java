package com.ecom.order_service.Mapper;

import com.ecom.order_service.dto.OrderRequest;
import com.ecom.order_service.dto.OrderResponse;
import com.ecom.order_service.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    public Order toEntity(OrderRequest request) {
        Order order  =new Order();
        order.setSkuCode(request.getSkuCode());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        return order;
    }
    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getOrderNumber(),
                order.getOrderStatus());
    }
}
