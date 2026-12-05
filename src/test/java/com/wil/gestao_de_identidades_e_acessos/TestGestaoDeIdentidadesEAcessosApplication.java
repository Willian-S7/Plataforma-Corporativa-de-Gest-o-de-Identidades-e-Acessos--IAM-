package com.wil.gestao_de_identidades_e_acessos;

import org.springframework.boot.SpringApplication;

public class TestGestaoDeIdentidadesEAcessosApplication {

	public static void main(String[] args) {
		SpringApplication.from(GestaoDeIdentidadesEAcessosApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
