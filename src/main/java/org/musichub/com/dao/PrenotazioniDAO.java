package org.musichub.com.dao;

import org.musichub.com.model.Prenotazione;

import java.util.List;

public interface PrenotazioniDAO {
    List<Prenotazione> cercaPrenotazioni(Integer userID);
    void salvaPrenotazione(Prenotazione prenotazione);
}
