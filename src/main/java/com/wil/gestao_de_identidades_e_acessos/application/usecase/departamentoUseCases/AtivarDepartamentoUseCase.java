package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoIsAtivoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

import jakarta.transaction.Transactional;

@Service 
public class AtivarDepartamentoUseCase {

    private final DepartamentoRepository departamentoRepository;
    private final BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    public AtivarDepartamentoUseCase(DepartamentoRepository departamentoRepository, BuscarDepartamentoUseCase buscarDepartamentoUseCase) {
        this.buscarDepartamentoUseCase = buscarDepartamentoUseCase;
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional 
    public Departamento ativarDepartamento(Long id) {
        Departamento departamento = buscarDepartamentoUseCase.buscarDepartamentoById(id);

        if(departamento.isAtivo()) {
            throw new DepartamentoIsAtivoException("Departamento já ativo");
        }

        departamento.setAtivo(true);
        return departamentoRepository.save(departamento);
    }
}
