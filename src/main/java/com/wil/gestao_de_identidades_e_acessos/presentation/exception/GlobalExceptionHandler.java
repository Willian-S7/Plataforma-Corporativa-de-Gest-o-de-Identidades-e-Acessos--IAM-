package com.wil.gestao_de_identidades_e_acessos.presentation.exception;

import java.time.Instant;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoIsAtivoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoJaExistenteException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoNotFoundException;
import com.wil.gestao_de_identidades_e_acessos.presentation.dto.response.ErroResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DepartamentoNotFoundException.class)
    public ResponseEntity<ErroResponse> tratarDepartamentoNotFound(DepartamentoNotFoundException exception) {
        ErroResponse erro = new ErroResponse(
            HttpStatus.NOT_FOUND.value(), exception.getMessage(), Instant.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler({ DepartamentoJaExistenteException.class,
        DepartamentoInativoException.class, DepartamentoIsAtivoException.class })
    public ResponseEntity<ErroResponse> tratarConflitos(RuntimeException exception) {
        ErroResponse erro = new ErroResponse(
            HttpStatus.CONFLICT.value(), exception.getMessage(), Instant.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarMethodArgumentNotValidException(MethodArgumentNotValidException exception){

        String message = exception.getBindingResult().getFieldErrors().stream().map(erro -> erro.getField() + ": " + erro.getDefaultMessage()).collect(Collectors.joining("; "));

        ErroResponse erro = new ErroResponse(
            HttpStatus.BAD_REQUEST.value(), message, Instant.now()
        );

        return ResponseEntity.badRequest().body(erro);
    }
}
