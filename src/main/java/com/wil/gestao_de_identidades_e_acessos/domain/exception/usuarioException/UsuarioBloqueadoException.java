package com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException;

public class UsuarioBloqueadoException extends RuntimeException {

    public UsuarioBloqueadoException(String message) {
        super(message);
    }

}
