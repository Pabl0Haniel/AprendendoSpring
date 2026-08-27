package com.loja.eu_primeiro_api;

import com.loja.eu_primeiro_api.model.Categoria;
import com.loja.eu_primeiro_api.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CargaDadosInicial implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;

    public CargaDadosInicial(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoriaRepository.count() == 0) {
            categoriaRepository.save(new Categoria("Eletrônicos")); // Será ID 1
            categoriaRepository.save(new Categoria("Periféricos")); // Será ID 2
            categoriaRepository.save(new Categoria("Informática"));  // Será ID 3
        }
    }
}
