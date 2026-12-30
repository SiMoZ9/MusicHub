package org.musichub.com.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ModelFactory {



    public Pagamento creaPagamento(LocalDate data, Double importo) {
        if (data == null || importo == null || importo <= 0) {
            throw new IllegalArgumentException("Dati di pagamento non validi.");
        }
        return new Pagamento(data, importo);
    }

    public Prenotazione creaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto, LocalDate data) {
        if (studente == null || lezione == null || orarioScelto == null || data == null) {
            throw new IllegalArgumentException("Impossibile creare la prenotazione: dati mancanti.");
        }
        return new Prenotazione(studente, lezione, orarioScelto, lezione.getData());
    }

    public Notifica creaNotifica(Utente destinatario, String messaggio, LocalDate data) {
        if (destinatario == null || messaggio == null || data == null) {
            throw new IllegalArgumentException("Impossibile creare la notifica: dati mancanti.");
        }
        return new Notifica(destinatario, messaggio, data);
    }


}
