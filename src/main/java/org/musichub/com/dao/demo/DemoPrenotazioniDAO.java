package org.musichub.com.dao.demo;

import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.enumerator.StatoPrenotazione;
import org.musichub.com.model.Prenotazione;

import java.util.ArrayList;
import java.util.List;

public class DemoPrenotazioniDAO implements PrenotazioniDAO {

    private static final List<Prenotazione> prenotazioni = new ArrayList<>();
    private static Integer counterID = 1;

    @Override
    public List<Prenotazione> cercaPrenotazioni(Integer userID) {
        List<Prenotazione> risultati = new ArrayList<>();
        if (userID == null)
            return risultati;

        for(Prenotazione p: prenotazioni) {
            boolean isStudenteRichiedente = (p.getStudente() != null) && userID.equals(p.getStudente().getUserID());
            boolean isInsegnanteLezione = (p.getLezione().getInsegnante() != null) && userID.equals(p.getLezione().getInsegnante().getUserID());

            if (isStudenteRichiedente || isInsegnanteLezione) {
                risultati.add(p);
            }
        }
        return risultati;
    }

    @Override
    public void salvaPrenotazione(Prenotazione prenotazione) {
        if (prenotazione.getPrenotazioneID() == null) {
            prenotazione.setStatoPrenotazione(StatoPrenotazione.IN_ATTESA);
            prenotazione.setPrenotazioneID(counterID++);
            prenotazioni.add(prenotazione);
        }
    }
}
