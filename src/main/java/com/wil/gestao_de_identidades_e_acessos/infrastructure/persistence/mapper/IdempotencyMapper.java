package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.wil.gestao_de_identidades_e_acessos.domain.model.Idempotency;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.entity.IdempotencyEntity;

@Component
public class IdempotencyMapper {

    public IdempotencyEntity toEntity(Idempotency idempotency) {
        IdempotencyEntity entity = new IdempotencyEntity(idempotency.getIdempotencyKey(),
        idempotency.getFingerPrint());
        entity.setUsuarioId(idempotency.getUsuarioId());
        return entity;
    }

    public Idempotency toDomain(IdempotencyEntity idempotency) {
        Idempotency domain = new Idempotency();
        domain.setIdempotencyKey(idempotency.getIdempotencyKey());
        domain.setFingerPrint(idempotency.getRequestFingerprint());
        domain.setUsuarioId(idempotency.getUsuarioId());
        return domain;
    }

}
