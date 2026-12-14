package dao;

import enumerator.Generi;
import enumerator.Strumenti;
import model.Lezione;

import java.time.LocalDate;
import java.util.List;

public interface LezioniDAO {
    List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere);
}
