package com.wil.gestao_de_identidades_e_acessos.domain.exception;

public class UsuarioNaoBloqueadoException extends RuntimeException {
    
    public UsuarioNaoBloqueadoException(String message) {
        super(message);
    }
}
