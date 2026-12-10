package com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException;

public class IdempotencyKeyReutilizadaException extends RuntimeException{

    public IdempotencyKeyReutilizadaException(String message) {
        super(message);
    }

}
