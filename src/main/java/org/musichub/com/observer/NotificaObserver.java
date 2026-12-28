package org.musichub.com.observer;

import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.enumerator.TipoPrenotazione;
import org.musichub.com.model.Lezione;
import org.musichub.com.model.Notifica;
import org.musichub.com.model.Prenotazione;
import org.musichub.com.model.Studente;

import java.time.LocalDate;
import java.time.ZoneId;

public class NotificaObserver implements Observer {

    private static final ZoneId ZONA_ITALIA = ZoneId.of("Europe/Rome");

    private final PrenotazioneSubject subject;
    private final NotificheDAO notificheDAO;

    public NotificaObserver(PrenotazioneSubject subject, NotificheDAO notificheDAO) {
        if (subject == null) {
            throw new IllegalArgumentException("Il subject non può essere nullo.");
        }
        if (notificheDAO == null) {
            throw new IllegalArgumentException("La NotificheDAO non può essere nulla.");
        }
        this.subject = subject;
        this.notificheDAO = notificheDAO;
    }

    @Override
    public void update() {
        Prenotazione prenotazione = subject.getUltimaPrenotazione();
        TipoPrenotazione evento = subject.getUltimoEvento();

        if (prenotazione == null || evento == null) {
            return;
        }

        Notifica notifica = creaNotifica(prenotazione, evento);
        if (notifica == null) {
            return;
        }

        notificheDAO.salvaNotifica(notifica);
    }

    private Notifica creaNotifica(Prenotazione prenotazione, TipoPrenotazione evento) {
        return switch (evento) {
            case NUOVA_PRENOTAZIONE -> creaNotificaPerInsegnante(prenotazione);
            case STATO_AGGIORNATO -> creaNotificaPerStudente(prenotazione);
        };
    }

    private Notifica creaNotificaPerInsegnante(Prenotazione prenotazione) {
        Lezione lezione = prenotazione.getLezione();
        if (lezione == null || lezione.getInsegnante() == null) {
            return null;
        }

        Studente studente = prenotazione.getStudente();
        String nomeStudente = (studente != null && studente.getNome() != null)
                ? studente.getNome()
                : "uno studente";
        String strumento = lezione.getStrumento() != null
                ? lezione.getStrumento().toString()
                : "lezione";
        String quando = formattaDataOra(prenotazione, " per il ");

        String messaggio = "Nuova prenotazione da " + nomeStudente + " (" + strumento + ")" + quando;
        return new Notifica(lezione.getInsegnante(), messaggio, LocalDate.now(ZONA_ITALIA));
    }

    private Notifica creaNotificaPerStudente(Prenotazione prenotazione) {
        Studente studente = prenotazione.getStudente();
        if (studente == null) {
            return null;
        }

        Lezione lezione = prenotazione.getLezione();
        String insegnante = (lezione != null && lezione.getInsegnante() != null)
                ? prenotazione.getNomeInsegnante()
                : "insegnante";
        String stato = prenotazione.getStatoPrenotazione() != null
                ? prenotazione.getStatoPrenotazione().toString()
                : "AGGIORNATA";
        String quando = formattaDataOra(prenotazione, " del ");

        String messaggio = "Prenotazione" + quando + " con " + insegnante + ": " + stato;
        return new Notifica(studente, messaggio, LocalDate.now(ZONA_ITALIA));
    }

    private String formattaDataOra(Prenotazione prenotazione, String prefissoData) {
        StringBuilder sb = new StringBuilder();
        if (prenotazione.getDataPrenotazione() != null) {
            sb.append(prefissoData).append(prenotazione.getDataPrenotazione());
        }
        if (prenotazione.getOrarioScelto() != null) {
            sb.append(" alle ").append(prenotazione.getOrarioScelto());
        }
        return sb.toString();
    }
}
