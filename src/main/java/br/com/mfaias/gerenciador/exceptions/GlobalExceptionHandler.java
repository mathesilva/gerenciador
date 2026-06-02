package br.com.mfaias.gerenciador.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ErroNaoEncontrado.class)
    public ResponseEntity<String>IDnaoencontrado(ErroNaoEncontrado e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String>Runtime(RuntimeException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}