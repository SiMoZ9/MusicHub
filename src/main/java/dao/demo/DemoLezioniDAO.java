package dao.demo;

import dao.LezioniDAO;
import enumerator.Generi;
import enumerator.Strumenti;
import model.Lezione;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DemoLezioniDAO implements LezioniDAO {
    List<Lezione> lezioniFiltrate;

    private static final List<Lezione> lezioni = new ArrayList<>();


    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere) {
        for (Lezione lezione: lezioni) {
            if (lezione.getData().isEqual(data) && lezione.getStrumento() == strumento && lezione.getGeneri() == genere) {
                lezioniFiltrate.add(lezione);
            }
        }
        return lezioniFiltrate;
    }
}
