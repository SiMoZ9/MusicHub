package org.musichub.com.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Pagamento {
    private LocalDate data;
    private Double importo;
    private Integer pagamentoID;
    private Lezione lezione;

    public Pagamento(LocalDate data, Double importo) {
        this.data = data;
        this.importo = importo;
    }

    public LocalDate getData() {
        return data;
    }

    public Double getImporto() {
        return importo;
    }

    public Integer getPagamentoID() {
        return pagamentoID;
    }
}
