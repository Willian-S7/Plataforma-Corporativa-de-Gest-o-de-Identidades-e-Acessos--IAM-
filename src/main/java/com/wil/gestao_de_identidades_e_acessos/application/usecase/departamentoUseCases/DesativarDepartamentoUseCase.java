package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

import jakarta.transaction.Transactional;

@Service 
public class DesativarDepartamentoUseCase {

    private final DepartamentoRepository departamentoRepository;
    private final BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    public DesativarDepartamentoUseCase(DepartamentoRepository departamentoRepository, BuscarDepartamentoUseCase buscarDepartamentoUseCase) {
        this.buscarDepartamentoUseCase = buscarDepartamentoUseCase;
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional
    public Departamento desativarDepartamento(Long id) {
        Departamento departamento = buscarDepartamentoUseCase.buscarDepartamentoById(id);

        if(!departamento.isAtivo()) {
            throw new DepartamentoInativoException("Departamento já inativo");
        }

        departamento.setAtivo(false);
        return departamentoRepository.save(departamento);
    }
}
