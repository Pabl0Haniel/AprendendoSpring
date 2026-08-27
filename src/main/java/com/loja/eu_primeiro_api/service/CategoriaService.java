package com.loja.eu_primeiro_api.service;

import com.loja.eu_primeiro_api.dto.CategoriaRequestDto;
import com.loja.eu_primeiro_api.dto.CategoriaResponseDto;
import com.loja.eu_primeiro_api.exception.RecursoNaoEncontradoException;
import com.loja.eu_primeiro_api.model.Categoria;
import com.loja.eu_primeiro_api.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaResponseDto> listarTodos(){
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaResponseDto::new)
                .toList();
    }

    public CategoriaResponseDto salvar(CategoriaRequestDto dto){
        Categoria categoria = new Categoria(dto.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return new CategoriaResponseDto(categoriaSalva);
    }

    public CategoriaResponseDto buscarPorId(Long id){
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada para o ID: "+id));
        return new CategoriaResponseDto(categoria);
    }

    public CategoriaResponseDto atualizar(Long id, CategoriaRequestDto dto){
        Categoria categoriaSalva = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada para o ID: "+id));

        categoriaSalva.setNome(dto.nome());
        Categoria categoriaAtualizada = categoriaRepository.save(categoriaSalva);
        return new CategoriaResponseDto(categoriaAtualizada);
    }

    public void deletar(Long id){
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada para o ID: "+id));

        categoriaRepository.delete(categoria);
    }
}
