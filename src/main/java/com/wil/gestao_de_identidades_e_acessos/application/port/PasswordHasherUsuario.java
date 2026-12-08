package com.wil.gestao_de_identidades_e_acessos.application.port;

public interface PasswordHasherUsuario {

    String hash(String senha);

    boolean matches(String senha, String senhaHash);

}
