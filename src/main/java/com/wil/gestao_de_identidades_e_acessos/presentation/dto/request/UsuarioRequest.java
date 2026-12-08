package com.wil.gestao_de_identidades_e_acessos.presentation.dto.request;

import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
    @NotBlank @Size (max = 150)
    String nome,

    @NotBlank @Email @Size (max = 150)
    String email,

    @NotBlank
    String senha,

    @Positive
    Long departamentoId
) {

}
