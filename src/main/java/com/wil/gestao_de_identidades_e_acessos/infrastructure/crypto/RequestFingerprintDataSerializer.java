package com.wil.gestao_de_identidades_e_acessos.infrastructure.crypto;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.CriarUsuarioInput;

public class RequestFingerprintDataSerializer {

    public String serialize(CriarUsuarioInput input) {

        String dados = input.email() + "/" + input.nome() + "/" + input.departamentoId() + "/" + input.senha();

        return dados;
    }
}
