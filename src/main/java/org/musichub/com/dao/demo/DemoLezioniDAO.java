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

    private static final List<Lezione> lezioni = new ArrayList<>();
    private static final List<Insegnante> insegnanti = new ArrayList<>();

    static {
        insegnanti.add(new Insegnante(
                2, "prof", "Luigi", "Verdi", "1234",
                new ArrayList<>(),
                new ArrayList<>()
        ));
        lezioni.add(new Lezione(
                1,
                LocalDate.of(2026, 12, 24),
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                insegnanti.getFirst(),
                Strumenti.CHITARRA,
                Generi.Metal
        ));
        lezioni.add(new Lezione(
                2,
                LocalDate.of(2026, 12, 24),
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                insegnanti.getFirst(),
                Strumenti.CHITARRA,
                Generi.Metal
        ));
        lezioni.add(new Lezione(
                3,
                LocalDate.of(2026, 12, 25),
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                insegnanti.getFirst(),
                Strumenti.BATTERIA,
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
            if (lezione != null
                    && lezione.getData() != null
                    && lezione.getData().isEqual(data)
                    && lezione.getStrumento() == strumento
                    && lezione.getGenere() == genere) {
                lezioniFiltrate.add(lezione);
            }
        }
        return lezioniFiltrate;
    }

    @Override
    public Lezione cercaLezionePerId(Integer lezioneId) {
        if (lezioneId == null) {
            return null;
        }
        for (Lezione l : lezioni) {
            if (l != null && lezioneId.equals(l.getLezioneID())) {
                return l;
            }
        }
        return null;
    }
}
