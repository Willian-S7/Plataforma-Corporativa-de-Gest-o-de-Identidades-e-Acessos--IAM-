package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.adapter;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.wil.gestao_de_identidades_e_acessos.application.port.IdempotencyRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Idempotency;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.mapper.IdempotencyMapper;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.repository.IdempotencyJpaRepository;

@Repository
public class IdempotencyAdapter implements IdempotencyRepository{

    private final IdempotencyJpaRepository idempotencyJpaRepository;
    private final IdempotencyMapper idempotencyMapper;

    public IdempotencyAdapter(IdempotencyJpaRepository idempotencyJpaRepository, IdempotencyMapper idempotencyMapper) {
        this.idempotencyJpaRepository = idempotencyJpaRepository;
        this.idempotencyMapper = idempotencyMapper;
    }

    @Override
    public Optional<Idempotency> buscarPorChave(String idempotencyKey) {
        return idempotencyJpaRepository.findById(idempotencyKey)
                .map(idempotency -> idempotencyMapper.toDomain(idempotency));
    }

    @Override
    public void concluir(String idempotencyKey, Long usuarioId) {

        int linhasAtualizadas = idempotencyJpaRepository.concluir(
        idempotencyKey, usuarioId
        );

        if (linhasAtualizadas != 1) {
        throw new IllegalStateException("Não foi possível concluir a idempotência.");
        }
    }

    @Override
    public boolean registrarSeNaoExistir(String idempotencyKey, String requestFingerprint) {
        return idempotencyJpaRepository.registrarSeNaoExistir(idempotencyKey, requestFingerprint) == 1;
    }
}
