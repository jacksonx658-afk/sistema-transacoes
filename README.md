# Sistema de Transações

API REST desenvolvida em Java para recebimento de transações financeiras e cálculo de estatísticas em tempo real (janela dos últimos 60 segundos). Projeto implementado como solução para o desafio técnico do Itaú Unibanco.

## Stack

* Java 17+
* Spring Boot
* Maven

## Endpoints

### `POST /transacao`
Registra uma nova transação em memória. Rejeita valores negativos ou datas futuras (`422 Unprocessable Entity`).

**Payload:**
```json
{
  "valor": 123.45,
  "dataHora": "2026-12-09T02:20:00.000-03:00"
}
```

### `DELETE /transacao`
Remove todas as transações armazenadas.

### `GET /estatistica`
Retorna o resumo estatístico (`count`, `sum`, `avg`, `min`, `max`) das transações ocorridas nos últimos 60 segundos.

## Como rodar localmente

Certifique-se de ter o JDK 17+ instalado na máquina.

```bash
git clone https://github.com
cd sistema-transacoes
./mvnw spring-boot:run
```

No Windows, utilize `mvnw.cmd spring-boot:run`. A aplicação subirá por padrão na porta `8080`.
