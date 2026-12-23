package org.musichub.com.model;

import java.time.LocalDate;

public class Pagamento {
    private final LocalDate data;
    private final Double importo;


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

}
