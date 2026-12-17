package com.educandoweb.webservice.dto.response.product;

import java.util.Set;
import java.util.stream.Collectors;

import com.educandoweb.webservice.dto.response.category.CategoryResponseDTO;
import com.educandoweb.webservice.model.Product;

public record ProductResponseDTO(
    Long id,
    String name,
    String description,
    Double price,
    String imgUrl,
    Set<CategoryResponseDTO> categories
) {
    public ProductResponseDTO(Product entity) {
        this(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getPrice(),
            entity.getImgUrl(),
            entity.getCategories().stream().map(CategoryResponseDTO::new).collect(Collectors.toSet())
        );
    }
}