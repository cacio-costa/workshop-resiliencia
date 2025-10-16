package br.com.alura.resiliencia.boleto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class NovoBoletoDto {

    private Long convenioId;
    private BigDecimal valor;

    private String status;

}
