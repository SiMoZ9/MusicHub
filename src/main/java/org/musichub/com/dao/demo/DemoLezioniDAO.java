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
        Insegnante prof = new Insegnante(
                4, "prof", "Luigi", "Verdi", "1234",
                new ArrayList<>()
        );
        insegnanti.add(prof);

        Lezione l1 = new Lezione(
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                Generi.METAL
        );
        l1.setLezioneID(1);
        l1.setData(LocalDate.of(2027, 1, 2));
        l1.setInsegnante(prof);
        l1.setStrumento(Strumenti.CHITARRA);
        lezioni.add(l1);

        Lezione l2 = new Lezione(
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                Generi.METAL
        );
        l2.setLezioneID(2);
        l2.setData(LocalDate.of(2026, 12, 30));
        l2.setInsegnante(prof);
        l2.setStrumento(Strumenti.CHITARRA);
        lezioni.add(l2);

        Lezione l3 = new Lezione(
                30,
                new ArrayList<>(List.of(LocalTime.of(9, 0), LocalTime.of(9, 30))),
                30.00,
                Generi.METAL
        );
        l3.setLezioneID(3);
        l3.setData(LocalDate.of(2026, 12, 25));
        l3.setInsegnante(prof);
        l3.setStrumento(Strumenti.BATTERIA);
        lezioni.add(l3);
    }

    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere, double prezzo) {
        List<Lezione> lezioniFiltrate = new ArrayList<>();

        if (data == null || strumento == null || genere == null) {
            return lezioniFiltrate;
        }

        for (Lezione lezione : lezioni) {
            if (lezione != null
                    && lezione.getData() != null
                    && lezione.getData().isEqual(data)
                    && lezione.getStrumento() == strumento
                    && lezione.getGenere() == genere
                    && lezione.getCosto() >= prezzo) {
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
