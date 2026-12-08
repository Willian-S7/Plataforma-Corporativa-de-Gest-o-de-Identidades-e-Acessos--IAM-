package com.wil.gestao_de_identidades_e_acessos.application.dto.input;


public record CriarUsuarioInput(
    String nome,
    String email,
    String senha,
    Long departamentoId
) {
}