package model;

import enumerator.StatoPrenotazione;

import java.time.LocalDate;

public class Prenotazione {
    private StatoPrenotazione statoPrenotazione;
    private LocalDate dataPrenotazione;
    private Integer prenotazioneID;
    private Integer userID;
    private Integer lezioneID;


    public Prenotazione(StatoPrenotazione statoPrenotazione, LocalDate dataPrenotazione, Integer prenotazioneID, Lezione lezioneID, Studente studente) {
        this.statoPrenotazione = statoPrenotazione;
        this.dataPrenotazione = dataPrenotazione;
        this.prenotazioneID = prenotazioneID;
        this.userID = studente.getUserID();
        this.lezioneID = lezione.getID();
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

    public Integer getUserID() {
        return userID;
    }

}
