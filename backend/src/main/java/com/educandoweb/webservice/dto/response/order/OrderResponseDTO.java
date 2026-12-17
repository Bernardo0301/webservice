package com.educandoweb.webservice.dto.response.order;

import java.time.Instant;
import java.util.List;

import com.educandoweb.webservice.dto.response.orderitem.OrderItemResponseDTO;
import com.educandoweb.webservice.dto.response.user.UserResponseDTO;
import com.educandoweb.webservice.enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

public record OrderResponseDTO(
    Long id,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    Instant moment,
    OrderStatus orderStatus,
    UserResponseDTO client,
    List<OrderItemResponseDTO> items,
    Double total
) {}