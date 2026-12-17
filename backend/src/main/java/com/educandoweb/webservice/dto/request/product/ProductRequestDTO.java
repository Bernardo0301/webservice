package com.educandoweb.webservice.dto.request.product;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequestDTO(
    @NotBlank(message = "O nome do produto é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    String name,

    @NotBlank(message = "A descrição é obrigatória.")
    String description,

    @NotNull(message = "O preço é obrigatório.")
    @Positive(message = "O preço deve ser maior que zero.")
    Double price,

    String imgUrl,

    @NotEmpty(message = "O produto deve pertencer a pelo menos uma categoria.")
    Set<Long> categoriesIds
) {}