package com.wil.gestao_de_identidades_e_acessos.application.port;

import java.util.Optional;

import com.wil.gestao_de_identidades_e_acessos.domain.model.Idempotency;

public interface IdempotencyRepository {

    boolean registrarSeNaoExistir(String idempotencyKey, String requestFingerprint);

    Optional<Idempotency> buscarPorChave(String idempotencyKey);

    void concluir(String indempotencyKey, Long usuarioId);
}
