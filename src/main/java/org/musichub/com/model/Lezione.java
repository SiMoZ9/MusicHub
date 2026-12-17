package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Lezione {
    private Integer lezioneID;
    private LocalDate data;
    private Integer durata;
    private List<LocalTime> orariDisponibili;
    private Double costo;
    private Insegnante insegnante;
    private Strumenti strumento;
    private Generi genere;

    public Lezione(Integer lezioneID, LocalDate data, Integer durata, List<LocalTime> orariDisponibili, Double costo, Insegnante insegnante, Strumenti strumento, Generi genere) {
        this.lezioneID = lezioneID;
        this.data = data;
        this.durata = durata;
        this.orariDisponibili = orariDisponibili;
        this.costo = costo;
        this.insegnante = insegnante;
        this.strumento = strumento;
        this.genere = genere;
    }

    public Integer getLezioneID() {
        return lezioneID;
    }

    public LocalDate getData() {
        return data;
    }

    public Integer getDurata() {
        return durata;
    }

    public List<LocalTime> getOrariDisponibili() {
        return orariDisponibili;
    }

    public Double getCosto() {
        return costo;
    }

    public String getNomeInsegnante() {
        return insegnante.getNome();
    }

    public Insegnante getInsegnante() {
        return insegnante;
    }

    public Strumenti getStrumento() {
        return strumento;
    }

    public Generi getGenere() {
        return genere;
    }

    public void setLezioneID(Integer lezioneID) {
        this.lezioneID = lezioneID;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void prenotaOrario(LocalTime orario) {
        orariDisponibili.remove(orario);
    }
    public void setInsegnante(Insegnante insegnante) {
        this.insegnante = insegnante;
    }

    public void setStrumento(Strumenti strumento) {
        this.strumento = strumento;
    }

    public boolean isOrarioDisponibile(LocalTime orario) {
        return orario != null && orariDisponibili.contains(orario);
    }

    public boolean haOrariDisponibili() {
        return orariDisponibili != null && !orariDisponibili.isEmpty();
    }

}