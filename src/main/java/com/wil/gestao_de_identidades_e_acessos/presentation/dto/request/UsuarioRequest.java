package com.wil.gestao_de_identidades_e_acessos.presentation.dto.request;

import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
    @NotBlank 
    String nome,
    String email,
    String senha,
    StatusUsuario status,
    Long departamentoId
) {

}
