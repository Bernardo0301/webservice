package com.educandoweb.webservice.mapper;

import org.springframework.stereotype.Component;

import com.educandoweb.webservice.dto.request.category.CategoryRequestDTO;
import com.educandoweb.webservice.dto.response.category.CategoryResponseDTO;
import com.educandoweb.webservice.model.Category;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO dto) {
        Category entity = new Category();
        entity.setName(dto.name());
        return entity;
    }

    public CategoryResponseDTO toResponse(Category entity) {
        return new CategoryResponseDTO(
            entity.getId(),
            entity.getName()
        );
    }
}