package org.musichub.com.bean;

import java.time.LocalDate;
import java.time.LocalTime;

public class PagamentoBean {
    private String numeroCarta;
    private String scadenza;
    private String cvv;
    private LocalDate data;
    private Double importo;
    private Integer pagamentoID;
    private Integer lezioneID;

    public PagamentoBean() {}

    public PagamentoBean(String numeroCarta, String scadenza, String cvv) {
        this.numeroCarta = numeroCarta;
        this.scadenza = scadenza;
        this.cvv = cvv;
    }
    public String getNumeroCarta() {
        return numeroCarta;
    }

    public void setNumeroCarta(String numeroCarta) {
        this.numeroCarta = numeroCarta;
    }

    public String getScadenza() {
        return scadenza;
    }

    public void setScadenza(String scadenza) {
        this.scadenza = scadenza;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Double getImporto() {
        return importo;
    }

    public void setImporto(Double importo) {
        this.importo = importo;
    }

    public Integer getPagamentoID() {
        return pagamentoID;
    }

    public void setPagamentoID(Integer pagamentoID) {
        this.pagamentoID = pagamentoID;
    }

    public Integer getLezioneID() {
        return lezioneID;
    }

    public void setLezioneID(Integer lezioneID) {
        this.lezioneID = lezioneID;
    }
}
