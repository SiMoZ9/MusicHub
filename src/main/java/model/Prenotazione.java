package model;

import enumerator.StatoPrenotazione;

import java.time.LocalDate;

public class Prenotazione {
    private StatoPrenotazione statoPrenotazione;
    private LocalDate dataPrenotazione;
    private Integer prenotazioneID;
    private Studente studente;
    private Lezione lezione;


    public Prenotazione(StatoPrenotazione statoPrenotazione, LocalDate dataPrenotazione, Integer prenotazioneID, Lezione lezione, Studente studente) {
        this.statoPrenotazione = statoPrenotazione;
        this.dataPrenotazione = dataPrenotazione;
        this.prenotazioneID = prenotazioneID;
        this.studente = studente;
        this.lezione = lezione;
    }

    public StatoPrenotazione getStatoPrenotazione() {
        return statoPrenotazione;
    }

    public LocalDate getDataPrenotazione() {
        return dataPrenotazione;
    }

    public Integer getPrenotazioneID() {
        return prenotazioneID;
    }

    public Studente getStudente() {
        return studente;
    }

    public Lezione getLezione() {
        return lezione;
    }

    public void setStatoPrenotazione(StatoPrenotazione statoPrenotazione) {
        this.statoPrenotazione = statoPrenotazione;
    }

    public void setPrenotazioneID(Integer id) {
        this.prenotazioneID = prenotazioneID;
    }

    public void conferma() {
        if (statoPrenotazione != StatoPrenotazione.IN_ATTESA) {
            throw new IllegalStateException("No");
        }
        this.statoPrenotazione = StatoPrenotazione.CONFERMATA;
    }

    public void rifiuta() {
        if (statoPrenotazione != StatoPrenotazione.IN_ATTESA) {
            throw new IllegalStateException("");
        }
        this.statoPrenotazione = StatoPrenotazione.ANNULLATA;

    }
}
