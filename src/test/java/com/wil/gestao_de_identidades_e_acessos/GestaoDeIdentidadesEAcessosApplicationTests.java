package com.wil.gestao_de_identidades_e_acessos;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class GestaoDeIdentidadesEAcessosApplicationTests {

	@Test
	void contextLoads() {
	}

}
