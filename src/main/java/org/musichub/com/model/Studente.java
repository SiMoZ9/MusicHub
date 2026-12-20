package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Studente extends Utente {
    private final List<Prenotazione> prenotazioniEffettuate;

    public Studente(Integer userID, String userName, String nome, String cognome,
                    String passwordHash, List<Strumenti> strumenti, List<Generi> generi) {
        this(userID, userName, nome, cognome, passwordHash, strumenti, generi, null);
    }

    public Studente(Integer userID, String userName, String nome, String cognome,
                    String passwordHash, List<Strumenti> strumenti, List<Generi> generi,
                    List<Prenotazione> prenotazioniEffettuate) {
        super(userID, userName, nome, cognome, passwordHash, strumenti, generi);
        this.prenotazioniEffettuate = (prenotazioniEffettuate != null)
                ? new ArrayList<>(prenotazioniEffettuate)
                : new ArrayList<>();
    }

    @Override
    public TipoUtente getTipo() {
        return TipoUtente.STUDENTE;
    }

    public List<Prenotazione> getPrenotazioniEffettuate() {
        return Collections.unmodifiableList(prenotazioniEffettuate);
    }

    public void aggiungiPrenotazione(Prenotazione prenotazione) {
        if (prenotazione == null) {
            throw new IllegalArgumentException("La prenotazione non può essere nulla.");
        }
        if (!appartieneAQuestoStudente(prenotazione)) {
            throw new IllegalArgumentException("La prenotazione appartiene a un altro studente.");
        }
        if (!contienePrenotazione(prenotazione)) {
            this.prenotazioniEffettuate.add(prenotazione);
        }
    }

    private boolean appartieneAQuestoStudente(Prenotazione p) {
        Studente proprietario = p.getStudente();
        if (proprietario == null) {
            return false;
        }
        return proprietario == this
                || (this.getUserID() != null && Objects.equals(this.getUserID(), proprietario.getUserID()));
    }

    private boolean contienePrenotazione(Prenotazione candidata) {
        for (Prenotazione p : prenotazioniEffettuate) {
            if (p == candidata) {
                return true;
            }
            if (candidata.getPrenotazioneID() != null
                    && Objects.equals(candidata.getPrenotazioneID(), p.getPrenotazioneID())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean miaPrenotazione(Prenotazione p) {
        return this.userID.equals(p.getStudente().getUserID());
    }
}
