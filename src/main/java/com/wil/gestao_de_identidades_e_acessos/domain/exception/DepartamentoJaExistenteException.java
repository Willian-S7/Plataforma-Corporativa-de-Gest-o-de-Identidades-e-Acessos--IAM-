package com.wil.gestao_de_identidades_e_acessos.domain.exception;

public class DepartamentoJaExistenteException extends RuntimeException {

    public DepartamentoJaExistenteException(String message) {
        super(message);
    }
}
