package com.loja.eu_primeiro_api.dto;

import com.loja.eu_primeiro_api.model.Produto;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        double preco,
        String categoriaNome
) {
    public ProdutoResponseDTO(Produto produto){
        this(produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getCategoria().getNome());
    }
}
