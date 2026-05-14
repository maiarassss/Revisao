package com.example.Revisao.repository;

import com.example.Revisao.model.Jogos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JogosDesenvolvedora extends JpaRepository<Jogos, Long> {
    List<Jogos> findByNomeContainingIgnoreCase(String titulo);
    List<Jogos> findByDesenvolvedoraIdDesenvolvedora(Long id);
    List<Jogos> findByGeneroContainingIgnoreCase(String genero);
}
