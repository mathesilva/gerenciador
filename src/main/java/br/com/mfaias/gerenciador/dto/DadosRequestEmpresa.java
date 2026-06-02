package br.com.mfaias.gerenciador.dto;

import java.time.LocalDate;

public record DadosRequestEmpresa(
        String nome,
        LocalDate dataAbertura
) {
}
