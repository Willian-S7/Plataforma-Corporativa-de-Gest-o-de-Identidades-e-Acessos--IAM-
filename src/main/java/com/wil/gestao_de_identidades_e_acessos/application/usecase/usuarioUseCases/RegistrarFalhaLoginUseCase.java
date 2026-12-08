package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;

public class RegistrarFalhaLoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public RegistrarFalhaLoginUseCase(UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
    }

    public void registrarFalha(Long usuarioId) {

        

    }

}
