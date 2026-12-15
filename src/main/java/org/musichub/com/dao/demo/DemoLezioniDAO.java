package org.musichub.com.dao.demo;

import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Lezione;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DemoLezioniDAO implements LezioniDAO {
    List<Lezione> lezioniFiltrate;

    private static final List<Lezione> lezioni = new ArrayList<>();
    private static final List<Insegnante> insegnanti = new ArrayList<>();


    static {
        lezioni.add(new Lezione());
    }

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
