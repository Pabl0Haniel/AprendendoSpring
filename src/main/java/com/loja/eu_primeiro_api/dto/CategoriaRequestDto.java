package com.loja.eu_primeiro_api.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDto(
        @NotBlank(message = "O nome é obrigatório")
        String nome
) {
}
