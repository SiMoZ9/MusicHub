package org.musichub.com.model;

import org.musichub.com.enumerator.StatoPrenotazione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

public class Prenotazione {
    private StatoPrenotazione statoPrenotazione;
    private LocalDate dataPrenotazione;
    private Integer prenotazioneID;
    private final Studente studente;
    private final Lezione lezione;
    private LocalTime orarioScelto;


    public Prenotazione(StatoPrenotazione statoPrenotazione, LocalDate dataPrenotazione, Integer prenotazioneID, Lezione lezione, Studente studente) {
        this.statoPrenotazione = statoPrenotazione;
        this.dataPrenotazione = dataPrenotazione;
        this.prenotazioneID = prenotazioneID;
        this.studente = studente;
        this.lezione = lezione;
    }

    public Prenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto, LocalDate data) {
        this.studente = studente;
        this.lezione = lezione;
        this.orarioScelto = orarioScelto;
        this.dataPrenotazione = data;
        this.statoPrenotazione = StatoPrenotazione.IN_ATTESA;
    }

    public void setDataPrenotazione(LocalDate dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }

    public LocalTime getOrarioScelto() {
        return orarioScelto;
    }

    public void setOrarioScelto(LocalTime orarioScelto) {
        this.orarioScelto = orarioScelto;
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
        this.prenotazioneID = id;
    }


    public void conferma() {
        if (this.statoPrenotazione != StatoPrenotazione.IN_ATTESA) {
            throw new IllegalStateException(
                    "Impossibile confermare la prenotazione #" + this.prenotazioneID
                            + ": stato attuale = " + this.statoPrenotazione);
        }
        this.statoPrenotazione = StatoPrenotazione.CONFERMATA;
    }

    public void rifiuta() {
        if (statoPrenotazione != StatoPrenotazione.IN_ATTESA) {
            throw new IllegalStateException("");
        }
        this.statoPrenotazione = StatoPrenotazione.ANNULLATA;
    }

    private boolean isAttiva() {
        return this.statoPrenotazione == StatoPrenotazione.IN_ATTESA
                || this.statoPrenotazione == StatoPrenotazione.CONFERMATA;
    }

    public boolean isPrenotazioneAncoraValida() {
        if (!isAttiva() || this.lezione == null || this.lezione.getData() == null) {
            return false;
        }
        return !this.lezione.getData().isBefore(LocalDate.now(ZoneId.of("Europe/Rome")));
    }

    public String getNomeInsegnante() {
        return lezione.getNomeInsegnante();
    }

    public Integer getLezioneID() {
        return lezione.getLezioneID();
    }

}
