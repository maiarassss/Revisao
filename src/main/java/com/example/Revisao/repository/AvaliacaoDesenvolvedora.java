package com.example.Revisao.repository;

import com.example.Revisao.model.Avaliacao;
import com.example.Revisao.model.Jogos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoDesenvolvedora extends JpaRepository<Avaliacao, Long> {
    List<Jogos> findByIdJogo(Long id);
}
