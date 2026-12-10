package com.wil.gestao_de_identidades_e_acessos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GestaoDeIdentidadesEAcessosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaoDeIdentidadesEAcessosApplication.class, args);
	}

}
