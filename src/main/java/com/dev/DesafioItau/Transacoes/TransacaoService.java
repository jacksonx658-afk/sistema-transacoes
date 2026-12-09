package com.dev.DesafioItau.Transacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.OffsetDateTime;


@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public void validarTransacao(TransacaoDTO transacaoDTO){

        // Erro para valor e dataHora inválidos ou nulos
        if (transacaoDTO == null || transacaoDTO.getValor() == null || transacaoDTO.getDataHora() == null) {
            throw new IllegalArgumentException("Valor e a data são obrigatórios.");
        }

        // Erro para valores menores ou iguais que 0
        if (transacaoDTO.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transação não pode ser negativo!");

        // Erro para datas no futuro
        }
        if (transacaoDTO.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Erro na data e hora da transacao!");
        }
    }
    public void deletarDados(TransacaoDTO transacaoDTO){
        if (transacaoRepository.listaDeTransacoes.contains(transacaoDTO)) {
            transacaoRepository.deletarDados(transacaoDTO);
        } else throw new IllegalArgumentException("A transaçao nao existe!");
    }
}




