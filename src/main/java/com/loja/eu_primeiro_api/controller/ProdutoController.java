package com.loja.eu_primeiro_api.controller;

import com.loja.eu_primeiro_api.dto.ProdutoRequestDTO;
import com.loja.eu_primeiro_api.dto.ProdutoResponseDTO;
import com.loja.eu_primeiro_api.model.Produto;
import com.loja.eu_primeiro_api.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    @GetMapping
    public Page<ProdutoResponseDTO> listar(@PageableDefault(size = 5,sort = "nome")Pageable pageable){

        return produtoService.listarTodos(pageable);
    }

    @GetMapping("/{id}")
    public ProdutoResponseDTO buscarPorId(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }

    @PostMapping
    public ProdutoResponseDTO cadastrar(@Valid @RequestBody ProdutoRequestDTO dto){
        return produtoService.salvar(dto);
    }

    @PutMapping("/{id}")
    public ProdutoResponseDTO atualizar(@PathVariable Long id,@Valid@RequestBody ProdutoRequestDTO produtoAtualizado){
        return produtoService.atualizar(id,produtoAtualizado);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        produtoService.deletar(id);
        return "Produto com ID " + id + " removido com sucesso!";
    }

    @GetMapping("/buscar-nome")
    public Page<ProdutoResponseDTO> buscarPorNome(@RequestParam String nome,@PageableDefault(size = 5, sort = "nome") Pageable pageable){
        return produtoService.buscarPorNome(nome,pageable);
    }

    @GetMapping("buscar-preco")
    public List<ProdutoResponseDTO> buscarPorPreco(@RequestParam double min, @RequestParam double max){
        return produtoService.buscarPorFaixaDePreco(min,max);
    }

    @GetMapping("buscar-preco-maior")
    public List<ProdutoResponseDTO> buscarPorPrecoMaior(@RequestParam double min){
        return produtoService.buscarPorPrecoMaior(min);
    }

    @GetMapping("buscar-preco-menor")
    public List<ProdutoResponseDTO> buscarPorPrecoMenor(@RequestParam double max){
        return produtoService.buscarPorPrecoMenor(max);
    }

}
