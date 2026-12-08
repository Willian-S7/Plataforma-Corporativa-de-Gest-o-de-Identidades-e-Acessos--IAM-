package com.wil.gestao_de_identidades_e_acessos.presentation.dto.response;

import java.time.Instant;

import com.wil.gestao_de_identidades_e_acessos.domain.enums.StatusUsuario;

public record UsuarioResponse (

    Long id,
    String nome,
    String email,
    StatusUsuario status,
    Instant dataCriacao,
    Instant dataAtualizacao,
    Long departamentoId
    
){

}
