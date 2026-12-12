package com.wil.gestao_de_identidades_e_acessos.application.port;

import java.util.UUID;

public interface TokenGenerator {

    String gerar(Long usuarioId, UUID sessaoId);

}
