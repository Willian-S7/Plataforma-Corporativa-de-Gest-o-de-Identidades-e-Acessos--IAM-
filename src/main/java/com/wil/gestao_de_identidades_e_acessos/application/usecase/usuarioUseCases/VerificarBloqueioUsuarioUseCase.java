package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioBloqueadoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

@Service
public class VerificarBloqueioUsuarioUseCase {
    
    private final UsuarioRepository usuarioRepository;
    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public VerificarBloqueioUsuarioUseCase (UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Usuario verificarBloqueioPorTempo(Long usuarioId) {

        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(usuarioId);

        if (usuario.getStatus() != StatusUsuario.BLOQUEADO) {
           return usuario;
        }

        if (usuario.getBloqueadoAte().isBefore(Instant.now())) {
            usuario.setBloqueadoAte(null);
            usuario.setStatus(StatusUsuario.ATIVO);
            usuario.setTentativasFalhas(0);
            usuarioRepository.save(usuario);
        } else {
            throw new UsuarioBloqueadoException("Usuário bloqueado");
        }

        return usuario;
    }
}
