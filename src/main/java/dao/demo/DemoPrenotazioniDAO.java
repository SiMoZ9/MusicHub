package dao.demo;

import dao.PrenotazioniDAO;
import model.Prenotazione;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class DemoPrenotazioniDAO implements PrenotazioniDAO {

    List<Prenotazione> prenotazioni = new ArrayList<>();
    Random rand = new Random(Integer.MAX_VALUE);

    Integer id = rand.nextInt();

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
            prenotazione.setPrenotazioneID(id);
            prenotazioni.add(prenotazione);
        }
    }
}
