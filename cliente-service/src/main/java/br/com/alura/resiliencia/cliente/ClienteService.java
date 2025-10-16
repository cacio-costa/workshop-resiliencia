package br.com.alura.resiliencia.cliente;

import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ClienteService {

    private RestClient scoreRestClient;

    public ClienteService() {
        scoreRestClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    public AnaliseDeCredito analiseDeCredito(Cliente cliente) {
        System.out.println("Analisando crédito para o cliente " + cliente.getCpf());

        return scoreRestClient.get()
                .uri("/score/{cpf}", cliente.getNumerosCpf())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .body(AnaliseDeCredito.class);
    }

}
