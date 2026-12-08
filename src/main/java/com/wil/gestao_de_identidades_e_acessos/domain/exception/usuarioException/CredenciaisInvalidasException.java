package com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException;

public class CredenciaisInvalidasException extends RuntimeException {

    public CredenciaisInvalidasException(String message) {
        super(message);
    }

}
