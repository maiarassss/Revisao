package com.example.Revisao.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DesenvolvedoraRequestDTO(

    @NotNull(message = "Preencha o id da desenvolvedora.")
    Long idDesenvolvedora,
    @NotBlank(message = "Preencha o nome da desenvolvedora.")
    String nome,
    String pais,
    @Min(value= 1971, message = "Ano não pode ser inferior a 1971.")
    @Max(value=2026, message = "Ano não pode ser superior ao ano atual.")
    Integer anoFundacao

) {
}
