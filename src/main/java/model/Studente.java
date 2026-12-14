package model;

import enumerator.Generi;
import enumerator.Strumenti;

import java.util.List;

public class Studente extends Utente{

    private final List<Prenotazione> prenotazioniEffettuate;

    public Studente(String userName, String nome, String cognome, List<Strumenti> strumenti, List<Generi> generi, List<Prenotazione> prenotazioniEffettuate) {
        super(userName, nome, cognome, strumenti, generi);
        this.prenotazioniEffettuate = prenotazioniEffettuate;
    }

    public List<Prenotazione> getPrenotazioniEffettuate() {
        return prenotazioniEffettuate;
    }

    private void aggiungiPrenotazione(Prenotazione prenotazione) {
        prenotazioniEffettuate.add(prenotazione);
    }

}
