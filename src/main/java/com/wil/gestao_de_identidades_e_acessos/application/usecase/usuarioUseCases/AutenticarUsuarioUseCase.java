package com.wil.gestao_de_identidades_e_acessos.application.usecase.usuarioUseCases;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.AutenticarUsuarioInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.PasswordHasherUsuario;
import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.CredenciaisInvalidasException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioBloqueadoException;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.usuarioException.UsuarioInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;

public class AutenticarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final PasswordHasherUsuario passwordHasherUsuario;

    public AutenticarUsuarioUseCase (UsuarioRepository usuarioRepository, PasswordHasherUsuario passwordHasherUsuario) {
        this.usuarioRepository = usuarioRepository;
        this.passwordHasherUsuario = passwordHasherUsuario;
    }

    public Usuario autenticarUsuario(AutenticarUsuarioInput input) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(input.email()).orElseThrow(() -> new CredenciaisInvalidasException("Email ou senha inválidos"));

        switch (usuario.getStatus()) {
            case INATIVO: throw new UsuarioInativoException("Usuário inativo");

            case BLOQUEADO: throw new   UsuarioBloqueadoException("Usuário bloqueado");

            case PENDENTE_ATIVACAO: throw new UsuarioPendenteException("Usuário pendente ativação");

            case ATIVO: return usuario;
        }

        passwordHasherUsuario.matches(input.senha(), usuario.getSenhaHash());
        return usuario;
    }
}
