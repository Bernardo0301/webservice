package com.educandoweb.webservice.dto.response.order;

import java.time.Instant;
import java.util.List;

import com.educandoweb.webservice.dto.response.orderitem.OrderItemResponseDTO;
import com.educandoweb.webservice.dto.response.user.UserResponseDTO;
import com.educandoweb.webservice.enums.OrderStatus;
import com.educandoweb.webservice.model.Order;
import com.fasterxml.jackson.annotation.JsonFormat;

public record OrderResponseDTO(
    Long id,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    Instant moment,
    OrderStatus orderStatus,
    UserResponseDTO client,
    List<OrderItemResponseDTO> items,
    Double total
) {
    public OrderResponseDTO(Order entity) {
        this(
            entity.getId(),
            entity.getMoment(),
            entity.getOrderStatus(),
            new UserResponseDTO(entity.getClient()),
            entity.getItems().stream().map(OrderItemResponseDTO::new).toList(),
            entity.getTotal()
        );
    }
}