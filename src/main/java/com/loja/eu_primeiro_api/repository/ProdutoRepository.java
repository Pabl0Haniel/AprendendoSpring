package com.loja.eu_primeiro_api.repository;

import com.loja.eu_primeiro_api.model.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto,Long> {
    Page<Produto> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    List<Produto> findByPrecoBetween(double precoMin, double precoMax);

    @Query("Select p from Produto p WHERE LOWER(p.nome) LIKE LOWER(CONCAT('%', :nome, '%')) AND p.preco <= :precoMax")
    List<Produto> buscarPorNomeEPrecoMaximo(@Param("nome") String nome, @Param("precoMax") double precoMax);

    List<Produto> findByPrecoGreaterThan(double preco);

    List<Produto> findByPrecoLessThanEqual(double preco);
}
