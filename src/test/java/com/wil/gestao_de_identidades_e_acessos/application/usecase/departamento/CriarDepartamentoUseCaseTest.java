package com.wil.gestao_de_identidades_e_acessos.application.usecase.departamento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wil.gestao_de_identidades_e_acessos.application.dto.input.CriarDepartamentoInput;
import com.wil.gestao_de_identidades_e_acessos.application.port.DepartamentoRepository;
import com.wil.gestao_de_identidades_e_acessos.application.usecase.departamentoUseCases.CriarDepartamentoUseCase;
import com.wil.gestao_de_identidades_e_acessos.domain.exception.departamentoException.DepartamentoJaExistenteException;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Departamento;

@ExtendWith (MockitoExtension.class)
public class CriarDepartamentoUseCaseTest {

    @Mock 
    private DepartamentoRepository departamentoRepository;

    @InjectMocks 
    private CriarDepartamentoUseCase criarDepartamentoUseCase;

    @Test
    void deveCriarDepartamentoTest(){
        when(departamentoRepository.existsByNomeIgnoreCase("TI")).thenReturn(false);

        when(departamentoRepository.save(any(Departamento.class))).thenAnswer(dep -> dep.getArgument(0));

        CriarDepartamentoInput input = new CriarDepartamentoInput("TI", "Tecnologia");

        Departamento departamento = criarDepartamentoUseCase.criarDepartamento(input);

        assertEquals("TI", departamento.getNome());
        assertEquals("Tecnologia", departamento.getDescricao());
    }

    @Test
    void lancarExcecaoSeDepartamentoJaExiste() {
        when(departamentoRepository.existsByNomeIgnoreCase("TI")).thenReturn(true);

        CriarDepartamentoInput input = new CriarDepartamentoInput("TI", "Tecnologia");

        assertThrows(DepartamentoJaExistenteException.class, () -> criarDepartamentoUseCase.criarDepartamento(input));

        verify(departamentoRepository, never()).save(any());
    }
}
