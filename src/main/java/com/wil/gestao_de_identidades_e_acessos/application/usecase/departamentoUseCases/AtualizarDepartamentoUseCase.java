package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.AtualizarDepartamentoInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoJaExistenteException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

import jakarta.transaction.Transactional;

@Service 
public class AtualizarDepartamentoUseCase {

    private final DepartamentoRepository departamentoRepository;
    private final BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    public AtualizarDepartamentoUseCase(DepartamentoRepository departamentoRepository, BuscarDepartamentoUseCase buscarDepartamentoUseCase) {
        this.departamentoRepository = departamentoRepository;
        this.buscarDepartamentoUseCase = buscarDepartamentoUseCase;
    }

    @Transactional
    public Departamento atualizarDepartamento(Long id, AtualizarDepartamentoInput input) {
        Departamento departamento = buscarDepartamentoUseCase.buscarDepartamentoById(id);

        if(!departamento.isAtivo()) {
            throw new DepartamentoInativoException("Departamento inativo não pode ser alterado");
        }

        if(departamentoRepository.existsByNomeIgnoreCaseAndIdNot(input.nome(), id)) {
            throw new DepartamentoJaExistenteException("Departamento já cadastrado");
        }

        departamento.setNome(input.nome());
        departamento.setDescricao(input.descricao());
        return departamentoRepository.save(departamento);
    }
}
