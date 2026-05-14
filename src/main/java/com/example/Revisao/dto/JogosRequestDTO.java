package com.example.Revisao.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JogosRequestDTO(

        @NotBlank(message = "Preencha o Id do jogo.")
        Long idJogo,
        @NotNull(message = "Preencha o título do jogo.")
        String titulo,
        String genero,
        @NotBlank
        @Min(value=0, message="Preço não pode ser menor que 0.")
        Double preco,
        Integer classificacaoIndicativa,
        String descricao
) {
}
