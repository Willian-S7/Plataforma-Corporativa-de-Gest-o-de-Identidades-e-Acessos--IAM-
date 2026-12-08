package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;
import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoNotFoundException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@Service 
public class BuscarDepartamentoUseCase {

     private final DepartamentoRepository departamentoRepository;

    public BuscarDepartamentoUseCase(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public Departamento buscarDepartamentoById(Long id){
        return departamentoRepository.findById(id)
                .orElseThrow(() -> new DepartamentoNotFoundException("Departamento não encontrado"));
    }
}
