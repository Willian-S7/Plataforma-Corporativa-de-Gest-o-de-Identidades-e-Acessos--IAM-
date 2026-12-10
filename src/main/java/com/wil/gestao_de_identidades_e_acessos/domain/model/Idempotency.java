package com.wil.gestao_de_identidades_e_acessos.domain.model;

public class Idempotency {
    private String idempotencyKey;
    private String requestFingerprint;
    private Long usuarioId;
    public String getIdempotencyKey() {
        return idempotencyKey;
    }
    public void setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }
    public String getFingerPrint() {
        return requestFingerprint;
    }
    public void setFingerPrint(String requestFingerprint) {
        this.requestFingerprint = requestFingerprint;
    }
    public Long getUsuarioId() {
        return usuarioId;
    }
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    public Idempotency() {
    }


}
