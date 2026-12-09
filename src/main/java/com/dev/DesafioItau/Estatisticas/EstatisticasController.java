package com.dev.DesafioItau.Estatisticas;

import com.dev.DesafioItau.Transacoes.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.OffsetDateTime;

@Slf4j
@RestController
@RequestMapping("/estatisticas")
public class EstatisticasController {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private EstatisticaProperties estatisticaProperties;

    @GetMapping
    public ResponseEntity estatistica() {
        // log de requisição criado via lombok
        log.info("Calculando estatísticas de transação em " +
                estatisticaProperties.segundos() + " segundos.");
        final var horaInicial = OffsetDateTime
                .now()
                .minusSeconds(estatisticaProperties.segundos());
        return ResponseEntity.ok(transacaoRepository.estatistica(horaInicial));

    }


}
