package br.com.alura.resiliencia.cliente;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class Cliente {

    private static final Map<Long, Cliente> CLIENTES = Map.of(
            1L, new Cliente(1L, "Fulano de Tal", "111.111.111-11"),
            2L, new Cliente(2L, "Beltrano do Mal", "222.222.222-22")
    );

    private Long id;
    private String nome;
    private String cpf;

    public static Cliente porId(Long id) {
        return CLIENTES.get(id);
    }

    public Long getNumerosCpf() {
        return Long.parseLong(cpf.replaceAll("\\D", ""));
    }
}
