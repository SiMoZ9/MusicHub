package org.musichub.com.bean;

import org.musichub.com.enumerator.Strumenti;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class LezioneBean {
    private Integer id;
    private String nomeInsegnante;
    private LocalDate data;
    private Strumenti strumento;
    private double costo;
    private List<LocalTime> orariDisponibili;
    private LocalTime orario;

    public LezioneBean() {}

    public Integer getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomeInsegnante() { return nomeInsegnante; }
    public void setNomeInsegnante(String nomeInsegnante) { this.nomeInsegnante = nomeInsegnante; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public Double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    public List<LocalTime> getOrariDisponibili() { return orariDisponibili; }
    public void setOrariDisponibili(List<LocalTime> orariDisponibili) { this.orariDisponibili = orariDisponibili; }

    public LocalTime getOrario() {
        return orario;
    }

    public void setOrario(LocalTime orario) {
        this.orario = orario;
    }

    public Strumenti getStrumento() {
        return strumento;
    }

    public void setStrumento(Strumenti strumentoNuovo) {
        strumento = strumentoNuovo;
    }
}
