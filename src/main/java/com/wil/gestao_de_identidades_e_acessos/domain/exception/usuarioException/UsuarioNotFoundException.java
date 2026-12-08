package com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException;

public class UsuarioNotFoundException extends RuntimeException {

    public UsuarioNotFoundException (String message) {
        super(message);
    }

}
