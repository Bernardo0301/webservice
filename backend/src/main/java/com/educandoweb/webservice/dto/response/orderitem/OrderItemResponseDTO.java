package com.educandoweb.webservice.dto.response.orderitem;

import com.educandoweb.webservice.model.OrderItem;

public record OrderItemResponseDTO(
    Long id,
    Long productId,
    String productName,
    Integer quantity,
    Double price,
    Double subTotal
) {
    public OrderItemResponseDTO(OrderItem entity) {
        this(
            entity.getId(),
            entity.getProduct().getId(),
            entity.getProduct().getName(),
            entity.getQuantity(),
            entity.getPrice(),
            entity.getSubTotal()
        );
    }
}