package desafio.itau.springboot.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
    @NotNull
    @Min(0)
    private Double value;

    @NotNull
    private OffsetDateTime dataHora;


    public Double getValue() {
        return value;
    }
     public OffsetDateTime getDataHora() {
        return dataHora;
     }

     
}
