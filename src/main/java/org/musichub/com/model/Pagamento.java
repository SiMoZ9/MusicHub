package org.musichub.com.model;

import java.time.LocalDate;

public class Pagamento {
    private LocalDate data;
    private Double importo;
    private Integer pagamentoID;

    public Pagamento(LocalDate data, Double importo, Lezione lezione) {
        this.data = data;
        this.importo = importo;
        this.pagamentoID = 10;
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
