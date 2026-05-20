package com.example.demo.service;

import com.example.demo.client.BrasilApiClient;
import com.example.demo.model.Empresa;
import com.example.demo.repository.EmpresaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmpresaServiceTest {

    @Mock
    private BrasilApiClient brasilApiClient;

    @Mock
    private EmpresaRepository empresaRepository;

    @InjectMocks
    private EmpresaService empresaService;

    @Test
    @DisplayName("Deve mapear JSON da API do governo para entidade Empresa corretamente")
    void deveBuscarESalvarEmpresaComSucesso() {
        String cnpjTeste = "00000000000191";
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("cnpj", cnpjTeste);
        mockResponse.put("razao_social", "BANCO DO BRASIL SA");
        mockResponse.put("nome_fantasia", "DIRECAO GERAL");
        mockResponse.put("logradouro", "SAUN QUADRA 5");
        mockResponse.put("municipio", "BRASILIA");

        when(brasilApiClient.buscarCnpj(cnpjTeste)).thenReturn(mockResponse);
        when(empresaRepository.save(any(Empresa.class))).thenAnswer(i -> i.getArguments()[0]);

        Empresa resultado = empresaService.buscarESalvar(cnpjTeste);

        Empresa esperada = new Empresa();
        esperada.setCnpj(cnpjTeste);
        esperada.setRazaoSocial("BANCO DO BRASIL SA");
        esperada.setNomeFantasia("DIRECAO GERAL");
        esperada.setLogradouro("SAUN QUADRA 5");
        esperada.setMunicipio("BRASILIA");

        assertThat(resultado)
            .usingRecursiveComparison()
            .isEqualTo(esperada);
    }
}