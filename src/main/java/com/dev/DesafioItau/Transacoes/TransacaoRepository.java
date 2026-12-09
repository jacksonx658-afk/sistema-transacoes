package com.dev.DesafioItau.Transacoes;

import com.dev.DesafioItau.Estatisticas.EstatisticaDTO;
import org.springframework.stereotype.Repository;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {


    List<TransacaoDTO> listaDeTransacoes = new ArrayList<>();

    // Salvar Dados
    public void salvarDdos(TransacaoDTO transacaoDTO){
        listaDeTransacoes.add(transacaoDTO);
    }

    // Deletar Dados
    public void deletarDados(TransacaoDTO transacaoDTO) {
        listaDeTransacoes.clear();
    }

    // Limpar depois de 60 segundos
    public void limparDados() {
    }

    public EstatisticaDTO estatistica(OffsetDateTime horaInicial) {
        System.out.println("horaInicial = " + horaInicial);
        System.out.println("agora       = " + OffsetDateTime.now());
        listaDeTransacoes.forEach(t ->
                System.out.println("transacao   = " + t.getValor() + " | " + t.getDataHora()));


        var summary = listaDeTransacoes.stream()
                .filter(t -> !t.getDataHora().isBefore(horaInicial))
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();

        if (summary.getCount() == 0) {
            return new EstatisticaDTO(0, 0.0, 0.0, 0.0, 0.0);
        }
        return new EstatisticaDTO(summary.getCount(), summary.getAverage(),
                summary.getMax(), summary.getMin(), summary.getSum());
    }


}
