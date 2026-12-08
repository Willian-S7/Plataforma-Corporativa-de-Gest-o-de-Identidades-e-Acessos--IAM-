package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamento;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.AtivarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.BuscarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@ExtendWith (MockitoExtension.class)
public class AtivarDepartamentoUseCaseTest {

    @Mock 
    private BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    @Mock 
    private DepartamentoRepository departamentoRepository;

    @InjectMocks 
    private AtivarDepartamentoUseCase ativarDepartamentoUseCase;

    @Test
    void deveAtivarDepartamentoTest(){

        Departamento departamento = new Departamento();
        departamento.setId(1L);
        departamento.setAtivo(false);

        when(buscarDepartamentoUseCase.buscarDepartamentoById(departamento.getId())).thenReturn(departamento);

        when(departamentoRepository.save(any(Departamento.class))).thenAnswer(dep -> dep.getArgument(0));

        Departamento departamentoAtivado = ativarDepartamentoUseCase.ativarDepartamento(departamento.getId());

        assertTrue(departamentoAtivado.isAtivo());
    }
}
