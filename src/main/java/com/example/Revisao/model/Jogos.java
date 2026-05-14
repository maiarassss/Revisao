package com.example.Revisao.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Jogos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idJogo;
    private String titulo;
    private String genero;
    private Double preco;
    private Integer classificacaoIndicativa;
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "idDesenvolvedora")
    private Desenvolvedora desenvolvedora;
}
