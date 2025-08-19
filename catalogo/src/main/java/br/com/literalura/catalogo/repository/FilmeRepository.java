package com.seuprojeto.literalura.repository;

import com.seuprojeto.literalura.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
}
