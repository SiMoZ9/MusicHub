package org.musichub.com.dao.demo;

import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.model.Prenotazione;

import java.util.ArrayList;
import java.util.List;

public class DemoPrenotazioniDAO implements PrenotazioniDAO {

    @SuppressWarnings("java:S2696")

    private static final List<Prenotazione> prenotazioni = new ArrayList<>();
    private static int counterID = 1;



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
        if (prenotazione == null) {
            throw new IllegalArgumentException("Impossibile salvare una prenotazione nulla");
        }

        if (prenotazione.getPrenotazioneID() == null) {
            prenotazione.setPrenotazioneID(counterID++);
            prenotazioni.add(prenotazione);
        } else {
            for (int i = 0; i < prenotazioni.size(); i++) {
                Prenotazione corrente = prenotazioni.get(i);
                if (corrente != null
                        && prenotazione.getPrenotazioneID().equals(corrente.getPrenotazioneID())) {
                    prenotazioni.set(i, prenotazione);
                    return;
                }
            }
            throw new IllegalStateException(
                    "Nessuna prenotazione trovata con ID " + prenotazione.getPrenotazioneID());
        }
    }
}
