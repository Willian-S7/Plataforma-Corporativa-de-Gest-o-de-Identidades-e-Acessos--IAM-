package com.wil.gestao_de_identidades_e_acessos.infrastructure.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.wil.gestao_de_identidades_e_acessos.application.port.PasswordHasherUsuario;

@Component
public class BCryptPasswordHasherUsuario implements PasswordHasherUsuario {

    private final PasswordEncoder passwordEncoder;

    public BCryptPasswordHasherUsuario(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String hash(String senha) {
        return passwordEncoder.encode(senha);
    }

    @Override
    public boolean matches(String senha, String senhaHash) {

        return passwordEncoder.matches(senha, senhaHash);
    }
}
