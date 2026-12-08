package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.CriarDepartamentoInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoJaExistenteException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

import jakarta.transaction.Transactional;

@Service 
public class CriarDepartamentoUseCase {

    private final DepartamentoRepository departamentoRepository;

    public CriarDepartamentoUseCase(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional 
    public Departamento criarDepartamento(CriarDepartamentoInput input) {
        Departamento departamento = new Departamento();

        if(departamentoRepository.existsByNomeIgnoreCase(input.nome())) {
            throw new DepartamentoJaExistenteException("Departamento já cadastrado");
        }

        departamento.setNome(input.nome());
        departamento.setDescricao(input.descricao());
        departamento.setDataCriacao(Instant.now());
        departamento.setAtivo(true);

        return departamentoRepository.save(departamento);
    }

}
