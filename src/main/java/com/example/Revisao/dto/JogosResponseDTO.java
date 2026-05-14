package com.example.Revisao.dto;

public record JogosResponseDTO(
        Long idJogo,
        String titulo,
        String genero,
        Double preco,
        Integer classificacaoIndicativa,
        String descricao
) {
}
