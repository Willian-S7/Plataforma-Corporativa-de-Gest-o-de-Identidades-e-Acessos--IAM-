package com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException;

public class UsuarioEmailJaExisteException extends RuntimeException {

    public UsuarioEmailJaExisteException(String message) {
        super(message);
    }

}
