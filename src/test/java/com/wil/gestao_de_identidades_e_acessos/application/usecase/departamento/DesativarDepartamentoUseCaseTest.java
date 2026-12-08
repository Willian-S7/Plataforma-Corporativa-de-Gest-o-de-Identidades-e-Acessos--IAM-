package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamento;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.BuscarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.DesativarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@ExtendWith (MockitoExtension.class)
public class DesativarDepartamentoUseCaseTest {

    @Mock 
    private DepartamentoRepository departamentoRepository;

    @Mock
    private BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    @InjectMocks 
    private DesativarDepartamentoUseCase desativarDepartamentoUseCase;

    @Test
    void deveDesativarDepartamentoTest(){
        
        Departamento departamento = new Departamento();
        departamento.setId(1L);
        departamento.setAtivo(true);

        when(buscarDepartamentoUseCase.buscarDepartamentoById(departamento.getId())).thenReturn(departamento);

        when(departamentoRepository.save(any(Departamento.class))).thenAnswer(dep -> dep.getArgument(0));

        Departamento departamentoAtivado = desativarDepartamentoUseCase.desativarDepartamento(departamento.getId());

        assertFalse(departamentoAtivado.isAtivo());
    }
}
