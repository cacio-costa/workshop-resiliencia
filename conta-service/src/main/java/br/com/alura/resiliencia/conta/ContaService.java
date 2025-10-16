package br.com.alura.resiliencia.conta;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ContaService {

    private RestClient clienteRestClient;

    public ContaService() {
        clienteRestClient = RestClient.builder()
            .baseUrl("http://localhost:8082")
                .build();
    }

    public Cliente buscaClienteDaConta(Long clienteId) {
        System.out.println("Buscando cliente " + clienteId + " para a conta...");

        return clienteRestClient.get()
                .uri("/clientes/{id}", clienteId)
                .retrieve()
                .body(Cliente.class);
    }
}
