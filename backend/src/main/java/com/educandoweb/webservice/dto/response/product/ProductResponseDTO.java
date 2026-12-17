package com.educandoweb.webservice.dto.response.product;

import java.util.Set;

import com.educandoweb.webservice.dto.response.category.CategoryResponseDTO;

public record ProductResponseDTO(
    Long id,
    String name,
    String description,
    Double price,
    String imgUrl,
    Set<CategoryResponseDTO> categories
) {}