package com.example.Revisao.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Desenvolvedora {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idDesenvolvedora;
        private String nome;
        private String pais;
        private Integer anoFundacao;

        @OneToMany(mappedBy = "diretor")
        private List<Jogos> jogo = new ArrayList<>();

}
