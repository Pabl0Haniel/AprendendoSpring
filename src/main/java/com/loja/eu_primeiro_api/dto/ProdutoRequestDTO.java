package com.loja.eu_primeiro_api.dto;

import com.loja.eu_primeiro_api.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @Positive(message = "O preço deve ser maior que zero")
        double preco,

        @NotNull(message = "O ID da categoria é obrigatório")
        Long categoriaId
){
}
