package dao;

import model.Prenotazione;

import java.util.List;

public interface PrenotazioniDAO {
    List<Prenotazione> cercaPrenotazioni(Integer userID);
    void salvaPrenotazione(Prenotazione prenotazione);
}
