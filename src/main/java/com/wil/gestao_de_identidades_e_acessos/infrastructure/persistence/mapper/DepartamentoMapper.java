package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.entity.DepartamentoEntity;

@Component 
public class DepartamentoMapper {

    public DepartamentoEntity toEntity(Departamento departamento) {
        DepartamentoEntity entity = new DepartamentoEntity();

        entity.setId(departamento.getId());
        entity.setNome(departamento.getNome());
        entity.setDescricao(departamento.getDescricao());
        entity.setDataCriacao(departamento.getDataCriacao());
        entity.setAtivo(departamento.isAtivo());

        return entity;
    }

    public Departamento toDomain(DepartamentoEntity entity) {
        Departamento departamento = new Departamento();

        departamento.setId(entity.getId());
        departamento.setNome(entity.getNome());
        departamento.setDescricao(entity.getDescricao());
        departamento.setDataCriacao(entity.getDataCriacao());
        departamento.setAtivo(entity.isAtivo());

        return departamento;
    }

}
