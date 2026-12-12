package com.wil.gestao_de_identidades_e_acessos.domain.exception.validationException;

public class RefreshTokenInvalidoException extends RuntimeException {

    public RefreshTokenInvalidoException(String message) {
        super(message);
    }

}
