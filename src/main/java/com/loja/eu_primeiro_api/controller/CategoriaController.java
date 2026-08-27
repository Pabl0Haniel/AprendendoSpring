package com.loja.eu_primeiro_api.controller;

import com.loja.eu_primeiro_api.dto.CategoriaRequestDto;
import com.loja.eu_primeiro_api.dto.CategoriaResponseDto;
import com.loja.eu_primeiro_api.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaResponseDto> listarTodos(){
        return categoriaService.listarTodos();
    }

    @GetMapping("{id}")
    public CategoriaResponseDto buscarPorId(@PathVariable Long id){
        return categoriaService.buscarPorId(id);
    }

    @PostMapping
    public CategoriaResponseDto salvar(@Valid @RequestBody CategoriaRequestDto dto){
        return categoriaService.salvar(dto);
    }

    @PutMapping("{id}")
    public CategoriaResponseDto atualizar(@PathVariable Long id, @Valid @RequestBody CategoriaRequestDto dto){
        return categoriaService.atualizar(id,dto);
    }

    @DeleteMapping("{id}")
    public String deletar(@PathVariable Long id){
        categoriaService.deletar(id);
        return "Categoria deletada com sucesso!";
    }
}
