package com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException;

public class DepartamentoNotFoundException extends RuntimeException{

    public DepartamentoNotFoundException(String message) {
        super(message);
    }
}
