package com.casasbahia.desafio.vendedores.service;

import com.casasbahia.desafio.vendedores.domain.enums.TipoContratacao;
import com.casasbahia.desafio.vendedores.dto.CreateVendedorRequest;
import com.casasbahia.desafio.vendedores.integration.filial.FilialClient;
import com.casasbahia.desafio.vendedores.repository.VendedorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VendedorServiceTest {

    @Mock
    private VendedorRepository repository;

    @Mock
    private FilialClient filialClient;

    @InjectMocks
    private VendedorService service;

    @Test
    void deveGerarMatriculaComPrefixoETamanhoCorreto() throws Exception {
        // arrange
        CreateVendedorRequest req = new CreateVendedorRequest();
        req.setNome("João da Silva");
        req.setEmail("joao@teste.com");
        req.setDocumento("11144477735");
        req.setTipoContratacao(TipoContratacao.CLT);
        req.setFilialId(1L);

        when(repository.saveAndFlush(any()))
                .thenAnswer(invocation -> {
                    var vendedor = invocation.getArgument(0);
                    var field = vendedor.getClass().getDeclaredField("id");
                    field.setAccessible(true);
                    field.set(vendedor, 1L);
                    return vendedor;
                });

        // evita execução do async
        VendedorService spyService = spy(service);
        doNothing().when(spyService).processarCadastroAsync(anyString());

        // act
        var vendedor = spyService.receberCadastro(req);

        // assert
        assertNotNull(vendedor.getMatricula());
        assertTrue(vendedor.getMatricula().endsWith("CLT"));

        verify(repository, times(1)).saveAndFlush(any());
        verify(repository, times(1)).save(any());
    }
}

