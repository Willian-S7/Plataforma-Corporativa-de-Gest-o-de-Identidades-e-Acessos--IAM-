package com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException;

public class DepartamentoJaExistenteException extends RuntimeException {

    public DepartamentoJaExistenteException(String message) {
        super(message);
    }
}
