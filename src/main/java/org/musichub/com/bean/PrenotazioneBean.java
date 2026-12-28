package org.musichub.com.bean;

import org.musichub.com.enumerator.StatoPrenotazione;

import java.time.LocalDate;
import java.time.LocalTime;


public class PrenotazioneBean {
    private Integer prenotazioneID;
    private Integer lezioneID;
    private StatoPrenotazione statoPrenotazione;
    private LocalDate data;
    private LocalTime ora;
    private String insegnante;
    private String studente;

    public LocalTime getOra() {
        return ora;
    }

    public void setOra(LocalTime ora) {
        this.ora = ora;
    }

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

    public StatoPrenotazione getStatoPrenotazione() {
        return statoPrenotazione;
    }

    public void setStatoPrenotazione(StatoPrenotazione statoPrenotazione) {
        this.statoPrenotazione = statoPrenotazione;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getInsegnante() {
        return insegnante;
    }

    public void setInsegnante(String insegnante) {
        this.insegnante = insegnante;
    }

    public String getStudente() {
        return studente;
    }

    public void setStudente(String studente) {
        this.studente = studente;
    }
}
