package org.musichub.com.dao;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Lezione;

import java.time.LocalDate;
import java.util.List;

public interface LezioniDAO {
    List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere, double prezzo);
    Lezione cercaLezionePerId(Integer lezioneId);
}
