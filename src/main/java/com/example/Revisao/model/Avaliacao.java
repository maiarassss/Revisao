package com.example.Revisao.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAvaliacao;
    private Integer nota;
    private String comentario;

    @ManyToOne
    @JoinColumn(name = "idFilme")
    private Jogos jogo;
}