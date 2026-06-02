package br.com.mfaias.gerenciador.dto;

import java.time.LocalDate;

public record DadosResponseEmpresa(
        String nome,
        LocalDate dataAbertura
) {
}
