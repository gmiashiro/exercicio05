package com.exercicios.exercicio.services;

import com.exercicios.exercicio.model.CategoriaModel;
import com.exercicios.exercicio.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    CategoriaRepository categoriaRepository;

    public CategoriaModel criarCategoria(CategoriaModel categoriaModel){
        return categoriaRepository.save(categoriaModel);
    }

    public void deleteById(Long id){
        categoriaRepository.deleteById(id);
    }

    public CategoriaModel findById(Long id){
        return categoriaRepository.findById(id).orElse(null);
    }

    public List<CategoriaModel> findAll(){
        return categoriaRepository.findAll();
    }
}
