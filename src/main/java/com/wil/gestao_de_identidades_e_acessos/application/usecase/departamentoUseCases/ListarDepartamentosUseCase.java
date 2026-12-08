package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@Service 
public class ListarDepartamentosUseCase {

    private final DepartamentoRepository departamentoRepository;

    public ListarDepartamentosUseCase(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public List<Departamento> listarDepartamentos() {
        return departamentoRepository.findAll();
    }
}
