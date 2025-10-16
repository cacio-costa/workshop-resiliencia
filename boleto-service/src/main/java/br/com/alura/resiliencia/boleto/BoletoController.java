package br.com.alura.resiliencia.boleto;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class BoletoController {

    @PostMapping("/boletos")
    public Map<String, Object> criaBoleto(@RequestBody NovoBoletoDto dto) {
        dto.setStatus("CRIADO");

        return Map.of(
            "codigo-de-barras", "23793.38128 60007.912345 65000.123456 1 67890000001000",
            "dados", dto
        );
    }
}
