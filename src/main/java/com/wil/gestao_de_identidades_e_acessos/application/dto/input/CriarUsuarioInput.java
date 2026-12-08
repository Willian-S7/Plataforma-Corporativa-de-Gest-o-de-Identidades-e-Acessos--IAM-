package com.wil.gestao_de_identidades_e_acessos.application.dto.input;

import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;

public record CriarUsuarioInput(
    String nome,
    String email,
    String senha,
    StatusUsuario status,
    Long departamentoId
) {
}