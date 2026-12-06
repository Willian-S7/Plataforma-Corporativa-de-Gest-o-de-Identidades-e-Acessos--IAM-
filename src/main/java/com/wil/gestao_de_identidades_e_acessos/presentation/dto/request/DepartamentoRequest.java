package com.wil.gestao_de_identidades_e_acessos.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartamentoRequest(
    @NotBlank @Size(max = 100)
    String nome,
    @NotBlank @Size(max = 255)
    String descricao
) {

}
