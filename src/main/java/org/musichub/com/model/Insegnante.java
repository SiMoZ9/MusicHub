package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.util.ArrayList;
import java.util.List;

public class Insegnante extends Utente {
    private final List<Lezione> lezioniCreate;

    public Insegnante(String userName, String nome, String cognome, List<Strumenti> strumenti, List<Generi> generi) {
        super(userName, nome, cognome, strumenti, generi);
        this.lezioniCreate = new ArrayList<>();
    }

    public Insegnante(String userName, String nome, String cognome, List<Strumenti> strumenti, List<Generi> generi, List<Lezione> lezioniCreate) {
        super(userName, nome, cognome, strumenti, generi);
        this.lezioniCreate = (lezioniCreate != null) ? new ArrayList<>(lezioniCreate) : new ArrayList<>();
    }

    public List<Lezione> getLezioniCreate() {
        return lezioniCreate;
    }

    public void aggiungiLezione(Lezione lezione) {
        if (lezione != null && !lezioniCreate.contains(lezione)) {
            lezioniCreate.add(lezione);
        }
    }
}
