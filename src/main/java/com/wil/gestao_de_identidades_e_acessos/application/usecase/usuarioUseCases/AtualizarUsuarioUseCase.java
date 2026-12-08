package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.AtualizarUsuarioInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.BuscarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioEmailJaExisteException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;


@Service
public class AtualizarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final BuscarDepartamentoUseCase buscarDepartamentoUseCase;
    private final BuscarUsuarioUseCase buscarUsuarioUseCase;

    public AtualizarUsuarioUseCase(UsuarioRepository usuarioRepository, BuscarUsuarioUseCase buscarUsuarioUseCase, BuscarDepartamentoUseCase buscarDepartamentoUseCase) {
        this.usuarioRepository = usuarioRepository;
        this.buscarUsuarioUseCase = buscarUsuarioUseCase;
        this.buscarDepartamentoUseCase = buscarDepartamentoUseCase;
    }

    @Transactional
    public Usuario atualizarUsuario(Long id, AtualizarUsuarioInput input) {

        Usuario usuario = buscarUsuarioUseCase.buscarUsuario(id);

        if (usuarioRepository.existsByEmailIgnoreCaseAndIdNot(input.email(), id)) {
            throw new UsuarioEmailJaExisteException("Email já cadastrado");
        }

        Departamento departamento = buscarDepartamentoUseCase.buscarDepartamentoById(input.departamentoId());

        if (!departamento.isAtivo()) {
            throw new DepartamentoInativoException("Departamento Inativo");
        }

        usuario.setNome(input.nome());
        usuario.setEmail(input.email());
        usuario.setDepartamentoId(input.departamentoId());
        usuario.setDataAtualizacao(Instant.now());

        return usuarioRepository.save(usuario);
    }
}
