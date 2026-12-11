CREATE TABLE idempotency (
    idempotency_key VARCHAR(255) PRIMARY KEY,
    request_fingerprint VARCHAR(255) NOT NULL,
    usuario_id BIGINT,

    CONSTRAINT fk_idempotency_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);