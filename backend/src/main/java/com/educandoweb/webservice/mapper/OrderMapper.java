package com.educandoweb.webservice.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.educandoweb.webservice.dto.response.order.OrderResponseDTO;
import com.educandoweb.webservice.model.Order;

@Component
public class OrderMapper {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private OrderItemMapper orderItemMapper;

    public OrderResponseDTO toResponse(Order entity) {
        return new OrderResponseDTO(
            entity.getId(),
            entity.getMoment(),
            entity.getOrderStatus(),
            userMapper.toResponse(entity.getClient()),
            entity.getItems().stream()
                .map(orderItemMapper::toResponse)
                .toList(),
            entity.getTotal()
        );
    }
}