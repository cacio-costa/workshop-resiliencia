package br.com.alura.resiliencia.cliente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnaliseDeCredito {

    private String cpf;
    private String situacao;
    private String motivo;

}
