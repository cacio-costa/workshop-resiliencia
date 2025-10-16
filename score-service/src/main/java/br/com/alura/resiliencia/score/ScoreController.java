package br.com.alura.resiliencia.score;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ScoreController {

    private SecureRandom rnd = new SecureRandom();

    @GetMapping("/score/{cpf}")
    public Map<String, Object> calculaScore(@PathVariable Long cpf) throws InterruptedException {
        int latenciaMinimaMs = 50;
        int latenciaMaximaMs = 500;
        double taxaDeErro = 0.95;

        int jitter = latenciaMinimaMs + rnd.nextInt(Math.max(1, latenciaMaximaMs - latenciaMinimaMs));
        Thread.sleep(jitter);

        // Falha aleatória
        if (rnd.nextDouble() < taxaDeErro) {
            throw new RuntimeException("Falha temporária na análise de crédito");
        }

        // Regra besta para ilustrar aprovado/reprovado
        String analise = cpf % 2 == 0 ? "APROVADO" : "REPROVADO";
        String motivo = cpf % 2 == 0 ? "" : "CPF ímpar";

        return Map.of(
                "cpf", cpf,
                "situacao", analise,
                "motivo", motivo
        );
    }
}
