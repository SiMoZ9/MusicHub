package org.musichub.com.model;

import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Insegnante extends Utente {
    private final List<Lezione> lezioniCreate = new ArrayList<>();

    public Insegnante(Integer userID, String userName, String nome, String cognome,
                      String passwordHash, List<Strumenti> strumenti) {
        super(userID, userName, nome, cognome, passwordHash, strumenti);
    }

    public Insegnante(Integer userID, String userName, String nome, String cognome,
                      String passwordHash) {
        this(userID, userName, nome, cognome, passwordHash, new ArrayList<>());
    }

    public Insegnante(Integer userID, String userName) {
        super(userID, userName);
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

    @Override
    public boolean puoConfermare() {
        return true;
    }
}
