package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioBloqueadoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

@Service
public class DesativarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public DesativarUsuarioUseCase(UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    public Usuario desativarUsuario (Long id) {
        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(id);

        if (usuario.getStatus() == StatusUsuario.INATIVO){
            throw new UsuarioInativoException("Usuário já ativo");
        }

        if (usuario.getStatus() == StatusUsuario.BLOQUEADO) {
            throw new UsuarioBloqueadoException("Usuário bloqueado");
        }

        usuario.setStatus(StatusUsuario.INATIVO);
        usuario.setDataAtualizacao(Instant.now());
        
        return usuarioRepository.save(usuario);
    }
}
