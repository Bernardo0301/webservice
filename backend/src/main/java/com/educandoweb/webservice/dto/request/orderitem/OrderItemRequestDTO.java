package com.educandoweb.webservice.dto.request.orderitem;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderItemRequestDTO(
    @NotNull(message = "O id do produto é obrigatório.")
    Long productId,

    @NotNull(message = "A quantidade é obrigatória.")
    @Positive(message = "A quantidade deve ser maior que zero.")
    Integer quantity
) {}