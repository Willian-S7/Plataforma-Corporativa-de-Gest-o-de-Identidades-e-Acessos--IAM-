package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.entity.IdempotencyEntity;


public interface IdempotencyJpaRepository extends JpaRepository<IdempotencyEntity, String> {

    @Modifying
    @Query(value = "INSERT INTO idempotency (idempotency_key, request_fingerprint) VALUES (:key, :fingerprint) ON CONFLICT (idempotency_key) DO NOTHING", nativeQuery = true)
    int registrarSeNaoExistir(@Param("key") String key, @Param("fingerprint") String fingerprint);

    @Modifying
    @Query(value = "UPDATE idempotency SET usuario_id = :usuarioId WHERE idempotency_key = :key", nativeQuery = true)
    int concluir(@Param("key") String key, @Param("usuarioId") Long usuarioId);
}
