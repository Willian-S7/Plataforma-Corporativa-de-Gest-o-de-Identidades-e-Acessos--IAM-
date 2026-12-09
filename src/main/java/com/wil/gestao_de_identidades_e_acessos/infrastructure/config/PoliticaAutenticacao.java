package com.wil.gestao_de_identidades_e_acessos.infrastructure.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "iam.autenticacao")
public record PoliticaAutenticacao(
    int limiteTentativas,
    Duration duracaoBloqueio
) {

}
