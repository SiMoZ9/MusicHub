package org.musichub.com.bean;

import org.musichub.com.enumerator.StatoPrenotazione;

import java.time.LocalDate;
import java.time.LocalTime;

public class PrenotazioneBean {
    private Integer prenotazioneID;
    private Integer lezioneID;
    private String nomeInsegnante;
    private LocalDate data;
    private LocalTime orario;
    private StatoPrenotazione statoPrenotazione;

    public Integer getPrenotazioneID() {
        return prenotazioneID;
    }

    public void setPrenotazioneID(Integer prenotazioneID) {
        this.prenotazioneID = prenotazioneID;
    }

    public Integer getLezioneID() {
        return lezioneID;
    }

    public void setLezioneID(Integer lezioneID) {
        this.lezioneID = lezioneID;
    }

    public String getNomeInsegnante() {
        return nomeInsegnante;
    }

    public void setNomeInsegnante(String nomeInsegnante) {
        this.nomeInsegnante = nomeInsegnante;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getOrario() {
        return orario;
    }

    public void setOrario(LocalTime orario) {
        this.orario = orario;
    }

    public StatoPrenotazione getStatoPrenotazione() {
        return statoPrenotazione;
    }

    public void setStatoPrenotazione(StatoPrenotazione statoPrenotazione) {
        this.statoPrenotazione = statoPrenotazione;
    }
}
