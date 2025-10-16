package br.com.alura.resiliencia.conta;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@AllArgsConstructor
public class ContaController {

    private ContaService contaService;

    @GetMapping("/contas/{id}/extrato")
    public ResponseEntity<Map<String, Object>> extrato(@PathVariable Long id) {
        Conta conta = Conta.porId(id);
        Cliente cliente = contaService.buscaClienteDaConta(conta.getClienteId());

        return ResponseEntity.ok().body(
                Map.of(
                    "conta", conta.getId(),
                    "tipo", conta.getTipo(),
                    "movimentacoes", conta.getMovimentacoes(),
                    "cliente", cliente
                )
        );
    }
}
