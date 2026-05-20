package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "brasil-api", url = "https://brasilapi.com.br/api")
public interface BrasilApiClient {

    @GetMapping("/cnpj/v1/{cnpj}")
    Map<String, Object> buscarCnpj(@PathVariable("cnpj") String cnpj);
}