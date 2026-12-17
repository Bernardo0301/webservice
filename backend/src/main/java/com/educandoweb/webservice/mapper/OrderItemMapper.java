package com.educandoweb.webservice.mapper;

import org.springframework.stereotype.Component;

import com.educandoweb.webservice.dto.response.orderitem.OrderItemResponseDTO;
import com.educandoweb.webservice.model.OrderItem;

@Component
public class OrderItemMapper {

    public OrderItemResponseDTO toResponse(OrderItem entity) {
        return new OrderItemResponseDTO(
            entity.getId(),
            entity.getProduct().getId(),
            entity.getProduct().getName(),
            entity.getQuantity(),
            entity.getPrice(),
            entity.getSubTotal()
        );
    }
}