package com.dev.DesafioItau.Transacoes;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @Autowired
    private TransacaoRepository transacaoRepository;

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody TransacaoDTO transacaoDTO){
        System.out.println("POST recebido: " + transacaoDTO);

        log.info("Enviada requisição de transação para o servidor.");
        try {
            transacaoService.validarTransacao(transacaoDTO);
            transacaoRepository.salvarDdos(transacaoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (IllegalArgumentException exception) {
            log.error("Erro de validação nesta transação.");
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();

        } catch (Exception e) {
            log.error("Erro inesperado de validação nesta transação.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deletar(@RequestBody TransacaoDTO transacaoDTO){
        log.info("Enviada requisição de deletar transação para o servidor.");
        transacaoService.deletarDados(transacaoDTO);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
