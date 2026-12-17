package com.educandoweb.webservice.dto.request.order;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import com.educandoweb.webservice.dto.request.orderitem.OrderItemRequestDTO;

public record OrderRequestDTO(
    @NotNull(message = "O id do cliente é obrigatório.")
    Long clientId,

    @Valid
    @NotEmpty(message = "O pedido deve conter pelo menos um item.")
    List<OrderItemRequestDTO> items
) {}