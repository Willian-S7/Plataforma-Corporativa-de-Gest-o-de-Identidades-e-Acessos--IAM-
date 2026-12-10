package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import java.time.Duration;
import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioNotFoundException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.config.PoliticaAutenticacao;

@Service
public class RegistrarFalhaLoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final PoliticaAutenticacao politicaAutenticacao;

    public RegistrarFalhaLoginUseCase(UsuarioRepository usuarioRepository, PoliticaAutenticacao politicaAutenticacao) {
        this.usuarioRepository = usuarioRepository;
        this.politicaAutenticacao = politicaAutenticacao;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void registrarFalha(Long usuarioId) {
        int limiteTentativas = politicaAutenticacao.limiteTentativas();
        Duration duracao = politicaAutenticacao.duracaoBloqueio();
        
        Usuario usuario = usuarioRepository.findByIdForUpdate(usuarioId)
        .orElseThrow(() -> new UsuarioNotFoundException("Usuario não encontrado"));;
        usuario.setTentativasFalhas(usuario.getTentativasFalhas() + 1);

        if (usuario.getTentativasFalhas() >= limiteTentativas) {
            usuario.setStatus(StatusUsuario.BLOQUEADO);
            usuario.setBloqueadoAte(Instant.now().plus(duracao));
        }

        usuarioRepository.save(usuario);
    }


}
