package com.exercicios.exercicio.repositories;

import com.exercicios.exercicio.model.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
}
