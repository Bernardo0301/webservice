package com.educandoweb.webservice.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.educandoweb.webservice.dto.request.product.ProductRequestDTO;
import com.educandoweb.webservice.dto.response.product.ProductResponseDTO;
import com.educandoweb.webservice.model.Product;

@Component
public class ProductMapper {

    @Autowired
    private CategoryMapper categoryMapper;

    public Product toEntity(ProductRequestDTO dto) {
        Product entity = new Product();
        entity.setName(dto.name());
        entity.setDescription(dto.description());
        entity.setPrice(dto.price());
        entity.setImgUrl(dto.imgUrl());
        return entity;
    }

    public ProductResponseDTO toResponse(Product entity) {
        return new ProductResponseDTO(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getPrice(),
            entity.getImgUrl(),
            entity.getCategories().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toSet())
        );
    }
}