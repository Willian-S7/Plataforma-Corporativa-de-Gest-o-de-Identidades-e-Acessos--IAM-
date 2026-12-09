package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

@Service
public class RegistrarLoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public RegistrarLoginUseCase (UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void registrarLogin(Long usuarioId) {
        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(usuarioId);

        usuario.setTentativasFalhas(0);
        usuarioRepository.save(usuario);
    }
}
