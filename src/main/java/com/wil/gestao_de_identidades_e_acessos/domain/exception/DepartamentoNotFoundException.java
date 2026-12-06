package com.wil.gestao_de_identidades_e_acessos.domain.exception;

public class DepartamentoNotFoundException extends RuntimeException{

    public DepartamentoNotFoundException(String message) {
        super(message);
    }
}
