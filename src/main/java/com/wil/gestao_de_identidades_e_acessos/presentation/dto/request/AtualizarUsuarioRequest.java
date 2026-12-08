package com.wil.gestao_de_identidades_e_acessos.presentation.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AtualizarUsuarioRequest(
    @NotBlank @Size (max = 150)
    String nome,

    @NotBlank @Email 
    String email,

    @Positive 
    Long departamentoId
) {

}
