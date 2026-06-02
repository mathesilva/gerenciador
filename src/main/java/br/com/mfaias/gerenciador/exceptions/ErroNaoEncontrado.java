package br.com.mfaias.gerenciador.exceptions;

public class ErroNaoEncontrado extends RuntimeException {
    public ErroNaoEncontrado(String message) {
        super(message);
    }
}
