package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioNaoBloqueadoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

@Service
public class DesbloquearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public DesbloquearUsuarioUseCase(UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    @Transactional
    public Usuario desbloquearUsuario(Long id) {
        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(id);

        if (usuario.getStatus() != StatusUsuario.BLOQUEADO) {
            throw new UsuarioNaoBloqueadoException("Usuário não está bloqueado");
        }

        usuario.setStatus(StatusUsuario.ATIVO);
        return usuarioRepository.save(usuario);
    }

}
