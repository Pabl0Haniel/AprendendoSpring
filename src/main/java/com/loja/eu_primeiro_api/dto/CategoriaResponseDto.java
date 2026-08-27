package com.loja.eu_primeiro_api.dto;

import com.loja.eu_primeiro_api.model.Categoria;

public record CategoriaResponseDto(
        Long id,
        String nome
) {
    public CategoriaResponseDto(Categoria categoria){
        this(categoria.getId(), categoria.getNome());
    }
}
