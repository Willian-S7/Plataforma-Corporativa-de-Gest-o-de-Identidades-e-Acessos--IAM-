package com.wil.gestao_de_identidades_e_acessos.infrastructure.security.jwt;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.wil.gestao_de_identidades_e_acessos.application.port.TokenGenerator;

@Component
public class JwtTokenGenerator implements TokenGenerator {

    @Override
    public String gerar(Long usuarioId, UUID sessaoId) {
        
        return null;
    }
}
