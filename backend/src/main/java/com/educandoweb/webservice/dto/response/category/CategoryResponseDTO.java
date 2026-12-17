package com.educandoweb.webservice.dto.response.category;

import com.educandoweb.webservice.model.Category;

public record CategoryResponseDTO(
    Long id,
    String name
) {
    public CategoryResponseDTO(Category entity) {
        this(entity.getId(), entity.getName());
    }
}