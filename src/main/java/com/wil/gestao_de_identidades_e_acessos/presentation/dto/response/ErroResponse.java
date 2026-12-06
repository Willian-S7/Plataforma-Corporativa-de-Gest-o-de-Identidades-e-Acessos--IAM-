package com.wil.gestao_de_identidades_e_acessos.presentation.dto.response;

import java.time.Instant;

public record ErroResponse(
    int status,
    String message,
    Instant timestamp
) {

}
