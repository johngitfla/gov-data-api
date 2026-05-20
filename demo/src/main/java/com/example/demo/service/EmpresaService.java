package com.example.demo.service;

import com.example.demo.client.BrasilApiClient;
import com.example.demo.model.Empresa;
import com.example.demo.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class EmpresaService {

    @Autowired
    private BrasilApiClient client;

    @Autowired
    private EmpresaRepository repository;

    public Empresa buscarESalvar(String cnpj) {
        Map<String, Object> dados = client.buscarCnpj(cnpj);

        Empresa empresa = new Empresa();
        empresa.setCnpj((String) dados.get("cnpj"));
        empresa.setRazaoSocial((String) dados.get("razao_social"));
        empresa.setNomeFantasia((String) dados.get("nome_fantasia"));
        empresa.setLogradouro((String) dados.get("logradouro"));
        empresa.setMunicipio((String) dados.get("municipio"));

        return repository.save(empresa);
    }
}