package com.dev.DesafioItau.Transacoes;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Validated
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransacaoDTO {

    @NotNull(message = "O valor da transação não pode ser nulo!")
    @Positive(message = "O valor da transação tem que ser maior que zero!")
    private BigDecimal valor;

    @NotNull(message = "A data da transação não pode ser nula!")
    @Positive(message = "A data da transação não pode ter valores negativos!")
    private OffsetDateTime dataHora;

}
