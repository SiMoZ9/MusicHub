package org.musichub.com.observer;

import org.musichub.com.enumerator.TipoPrenotazione;
import org.musichub.com.model.Prenotazione;

public class PrenotazioneSubject extends Subject {

    private Prenotazione ultimaPrenotazione;
    private TipoPrenotazione ultimoEvento;

    public Prenotazione getUltimaPrenotazione() {
        return ultimaPrenotazione;
    }

    public TipoPrenotazione getUltimoEvento() {
        return ultimoEvento;
    }

    public void notificaNuovaPrenotazione(Prenotazione prenotazione) {
        notificaEvento(prenotazione, TipoPrenotazione.NUOVA_PRENOTAZIONE);
    }

    public void notificaAggiornamentoStato(Prenotazione prenotazione) {
        notificaEvento(prenotazione, TipoPrenotazione.STATO_AGGIORNATO);
    }

    private void notificaEvento(Prenotazione prenotazione, TipoPrenotazione evento) {
        if (prenotazione == null) {
            throw new IllegalArgumentException("La prenotazione non può essere nulla.");
        }
        if (evento == null) {
            throw new IllegalArgumentException("Il tipo di evento non può essere nullo.");
        }
        this.ultimaPrenotazione = prenotazione;
        this.ultimoEvento = evento;
        notificaObservers();
    }
}
