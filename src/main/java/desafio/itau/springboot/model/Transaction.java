package desafio.itau.springboot.model;

import java.time.OffsetDateTime;

public class Transaction {
    private double value;
    private OffsetDateTime dataHora; 

    public Transaction(final double value, final OffsetDateTime dataHora) {
        this.value = value;
        this.dataHora = dataHora;
    }

    public double getValue() {
        return value;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }


}
