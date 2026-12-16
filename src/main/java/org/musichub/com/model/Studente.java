package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Studente extends Utente {
    private final List<Prenotazione> prenotazioniEffettuate;

    // Costruttore per un nuovo studente (ancora senza prenotazioni)
    public Studente(Integer userID, String userName, String nome, String cognome,
                    String passwordHash, List<Strumenti> strumenti, List<Generi> generi) {
        this(userID, userName, nome, cognome, passwordHash, strumenti, generi, null);
    }

    // Costruttore completo (es. ricostruzione da DAO con storico prenotazioni)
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

    // Ora public e protetto da null/duplicati
    public void aggiungiPrenotazione(Prenotazione prenotazione) {
        if (prenotazione != null && !prenotazioniEffettuate.contains(prenotazione)) {
            prenotazioniEffettuate.add(prenotazione);
        }
    }
}
