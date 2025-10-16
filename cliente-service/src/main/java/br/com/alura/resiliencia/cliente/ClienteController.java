package br.com.alura.resiliencia.cliente;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ClienteController {

    private SecureRandom rnd = new SecureRandom();
    private ClienteService clienteService;

    @GetMapping("/clientes/{id}/analise-de-credito")
    public ResponseEntity<Map<String, Object>> analiseDeCredito(@PathVariable Long id) {
        Cliente cliente = Cliente.porId(id);

        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }

        AnaliseDeCredito analiseDeCredito = clienteService.analiseDeCredito(cliente);
        return ResponseEntity.ok(Map.of(
                "cliente", cliente.getNome(),
                "analise", analiseDeCredito
        ));
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> clientePorId(@PathVariable Long id) {
        double taxaDeErro = 0.95;

        // Falha aleatória
        if (rnd.nextDouble() < taxaDeErro) {
            throw new RuntimeException("Falha temporária na consulta do cliente");
        }

        Cliente cliente = Cliente.porId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cliente);
    }

}
