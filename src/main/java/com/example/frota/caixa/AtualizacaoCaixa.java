package com.example.frota.caixa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AtualizacaoCaixa(
		Long id,

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull @Positive
        Double comprimento,

        @NotNull @Positive
        Double largura,

        @NotNull @Positive
        Double altura,

        @NotNull @Positive
        Double limitePeso
){}
