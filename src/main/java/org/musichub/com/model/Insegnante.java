package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Insegnante extends Utente {
    private final List<Lezione> lezioniCreate;

    // Costruttore per un nuovo insegnante (ancora senza lezioni)
    public Insegnante(Integer userID, String userName, String nome, String cognome,
                      String passwordHash, List<Strumenti> strumenti, List<Generi> generi) {
        this(userID, userName, nome, cognome, passwordHash, strumenti, generi, null);
    }

    // Ordine dei parametri corretto: nome, cognome, passwordHash coerenti con Utente
    public Insegnante(Integer userID, String userName, String nome, String cognome,
                      String passwordHash, List<Strumenti> strumenti, List<Generi> generi,
                      List<Lezione> lezioniCreate) {
        super(userID, userName, nome, cognome, passwordHash, strumenti, generi);
        this.lezioniCreate = (lezioniCreate != null)
                ? new ArrayList<>(lezioniCreate)
                : new ArrayList<>();
    }

    @Override
    public TipoUtente getTipo() {
        return TipoUtente.INSEGNANTE;
    }

    public List<Lezione> getLezioniCreate() {
        return Collections.unmodifiableList(lezioniCreate);
    }

    public void aggiungiLezione(Lezione lezione) {
        if (lezione != null && !lezioniCreate.contains(lezione)) {
            lezioniCreate.add(lezione);
        }
    }

    @Override
    public boolean miaPrenotazione(Prenotazione p) {
        return p != null
                && p.getLezione() != null
                && p.getLezione().getInsegnante() != null
                && this.userID != null
                && this.userID.equals(p.getLezione().getInsegnante().getUserID());

    }
}
