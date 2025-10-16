package br.com.alura.resiliencia.conta;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Conta {

    private static final Map<Long, Conta> CONTAS = Map.of(
            // FULANO
            1L, new Conta(1L, 1L, "Corrente", List.of("Depósito R$ 1.000,00", "Saque R$ 200,00", "Pix recebido de R$ 300,00")),

            // BELTRANO
            2L, new Conta(2L, 2L, "Poupança", List.of("Depósito R$ 5.000,00", "Saque R$ 1.000,00", "Crédito de empréstimo de R$ 2.000,00"))
    );

    private Long id;
    private Long clienteId;

    private String tipo;
    private List<String> movimentacoes;

    public static Conta porId(Long id) {
        return CONTAS.get(id);
    }

}
