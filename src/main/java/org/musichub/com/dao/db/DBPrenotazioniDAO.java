package org.musichub.com.dao.db;

import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.model.Prenotazione;

import java.util.List;

public class DBPrenotazioniDAO implements PrenotazioniDAO {
    @Override
    public List<Prenotazione> cercaPrenotazioni(Integer userID) {
        return List.of();
    }
    @Override
    public void salvaPrenotazione(Prenotazione prenotazione) {
        return;
    }

}
