package com.educandoweb.webservice.dto.response.orderitem;

public record OrderItemResponseDTO(
    Long id,
    Long productId,
    String productName,
    Integer quantity,
    Double price,
    Double subTotal
) {}