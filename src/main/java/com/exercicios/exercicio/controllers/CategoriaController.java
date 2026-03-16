package com.exercicios.exercicio.controllers;

import com.exercicios.exercicio.model.CategoriaModel;
import com.exercicios.exercicio.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/categoria")
public class CategoriaController {

    @Autowired
    CategoriaService categoriaService;

    @PostMapping
    public CategoriaModel save(CategoriaModel categoria){
        return categoriaService.criarCategoria(categoria);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        categoriaService.deleteById(id);
    }

    @GetMapping
    public List<CategoriaModel> findAllCategoria(){
        return categoriaService.findAll();
    }

    @GetMapping("/{id}")
    public CategoriaModel findById(@PathVariable Long id){
        return categoriaService.findById(id);
    }
}
