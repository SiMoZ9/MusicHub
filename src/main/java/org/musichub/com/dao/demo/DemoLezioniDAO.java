package org.musichub.com.dao.demo;

import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Lezione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DemoLezioniDAO implements LezioniDAO {
    List<Lezione> lezioniFiltrate;

    private static final List<Lezione> lezioni = new ArrayList<>();
    private static final List<Insegnante> insegnanti = new ArrayList<>();

    private static final Insegnante insegnante1 = new Insegnante("Peppe", "A", "B", List.of(Strumenti.Chitarra), List.of(Generi.Metal));

    static {
        lezioni.add(new Lezione(
                1,
                LocalDate.of(2026, 12, 20),
                60,
                List.of(LocalTime.of(10, 0), LocalTime.of(15, 30)),
                35.0,
                insegnante1,
                Strumenti.Chitarra,
                Generi.Metal
        ));
    }

    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere) {
        List<Lezione> lezioniFiltrate = new ArrayList<>();

        if (data == null || strumento == null || genere == null) {
            return lezioniFiltrate;
        }

        for (Lezione lezione : lezioni) {
            if (lezione.getData().isEqual(data)
                    && lezione.getStrumento() == strumento
                    && lezione.getGenere() == genere) {
                lezioniFiltrate.add(lezione);
            }
        }
        return lezioniFiltrate;
    }

}
