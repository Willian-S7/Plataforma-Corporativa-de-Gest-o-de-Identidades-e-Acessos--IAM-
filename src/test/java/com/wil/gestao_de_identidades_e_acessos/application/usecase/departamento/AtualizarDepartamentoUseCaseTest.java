package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.AtualizarDepartamentoInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.AtualizarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.BuscarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoInativoException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@ExtendWith (MockitoExtension.class)
public class AtualizarDepartamentoUseCaseTest {

    @Mock 
    private DepartamentoRepository departamentoRepository;

    @Mock
    private BuscarDepartamentoUseCase buscarDepartamentoUseCase;

    @InjectMocks 
    private AtualizarDepartamentoUseCase atualizarDepartamentoUseCase;

    @Test
    void deveAtualizarDepartamentoTest(){

        Departamento departamento = new Departamento();
        departamento.setAtivo(true);
        departamento.setId(1L);
        departamento.setNome("TEI");
        departamento.setDescricao("Tenologi");

        when(buscarDepartamentoUseCase.buscarDepartamentoById(1L)).thenReturn(departamento);

        when(departamentoRepository.existsByNomeIgnoreCaseAndIdNot("TI", 1L)).thenReturn(false);

        when(departamentoRepository.save(any(Departamento.class))).thenAnswer(dep -> dep.getArgument(0));

        AtualizarDepartamentoInput input = new AtualizarDepartamentoInput("TI", "Tecnologia");
        
        Departamento departamentoAtualizado = atualizarDepartamentoUseCase.atualizarDepartamento(departamento.getId(), input);

        assertEquals("TI", departamentoAtualizado.getNome());
        assertEquals("Tecnologia", departamentoAtualizado.getDescricao());

        verify(departamentoRepository, times(1)).save(any());
    }

    @Test 
    void lancarExcecaoSeDepartamentoATivoFalseTest(){

        Departamento departamento = new Departamento();
        departamento.setAtivo(false);
        departamento.setId(1L);
        departamento.setNome("TEI");
        departamento.setDescricao("Tenologi");

        when(buscarDepartamentoUseCase.buscarDepartamentoById(1L)).thenReturn(departamento);

        AtualizarDepartamentoInput input = new AtualizarDepartamentoInput("TI", "Tecnologia");

        assertThrows(DepartamentoInativoException.class, () -> atualizarDepartamentoUseCase.atualizarDepartamento(departamento.getId(), input));

        verify(departamentoRepository, never()).save(any());
    }
}
