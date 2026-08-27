package com.loja.eu_primeiro_api.service;

import com.loja.eu_primeiro_api.dto.ProdutoRequestDTO;
import com.loja.eu_primeiro_api.dto.ProdutoResponseDTO;
import com.loja.eu_primeiro_api.exception.RecursoNaoEncontradoException;
import com.loja.eu_primeiro_api.model.Categoria;
import com.loja.eu_primeiro_api.model.Produto;
import com.loja.eu_primeiro_api.repository.CategoriaRepository;
import com.loja.eu_primeiro_api.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository){
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Page<ProdutoResponseDTO> listarTodos(Pageable pageable){

        return produtoRepository.findAll(pageable)
                .map(ProdutoResponseDTO::new);
    }

    public ProdutoResponseDTO salvar(ProdutoRequestDTO dto){
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada!"));

        Produto produto = new Produto();
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setCategoria(categoria);

        Produto produtoSalvo = produtoRepository.save(produto);
        return new ProdutoResponseDTO(produtoSalvo);
    }

    public ProdutoResponseDTO buscarPorId(Long id){
        Produto produto =  produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado para o ID: "+ id));
        return new ProdutoResponseDTO(produto);
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto){
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado para o ID: "+ id));
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada!"));

        produtoExistente.setNome(dto.nome());
        produtoExistente.setPreco(dto.preco());
        produtoExistente.setCategoria(categoria);

        Produto produtoAtualizado = produtoRepository.save(produtoExistente);
        return new ProdutoResponseDTO(produtoAtualizado);
    }

    public void deletar(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado para o ID: "+ id));
        produtoRepository.delete(produto);
    }

    public Page<ProdutoResponseDTO> buscarPorNome(String nome,Pageable pageable){
        return produtoRepository.findByNomeContainingIgnoreCase(nome,pageable)
                .map(ProdutoResponseDTO::new);
    }

    public List<ProdutoResponseDTO> buscarPorFaixaDePreco(double min, double max){
        return produtoRepository.findByPrecoBetween(min,max)
                .stream()
                .map(ProdutoResponseDTO::new)
                .toList();
    }

    public List<ProdutoResponseDTO> buscarPorPrecoMaior(double min){
        return produtoRepository.findByPrecoGreaterThan(min).stream()
                .map(ProdutoResponseDTO::new).toList();
    }

    public List<ProdutoResponseDTO> buscarPorPrecoMenor(double max){
        return produtoRepository.findByPrecoLessThanEqual(max).stream()
                .map(ProdutoResponseDTO::new).toList();
    }
}
