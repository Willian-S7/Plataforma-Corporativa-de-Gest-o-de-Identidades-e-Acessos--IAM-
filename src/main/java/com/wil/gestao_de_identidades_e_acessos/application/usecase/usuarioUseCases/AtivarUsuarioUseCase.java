package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioAtivoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioBloqueadoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

@Service
public class AtivarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public AtivarUsuarioUseCase(UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    @Transactional
    public Usuario ativarUsuario(Long id) {

        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(id);

        if (usuario.getStatus() == StatusUsuario.ATIVO){
            throw new UsuarioAtivoException("Usuário já ativo");
        }

        if (usuario.getStatus() == StatusUsuario.BLOQUEADO) {
            throw new UsuarioBloqueadoException("Usuário bloqueado");
        }

        usuario.setStatus(StatusUsuario.ATIVO);
        usuario.setDataAtualizacao(Instant.now());
        
        return usuarioRepository.save(usuario);
    }
}
