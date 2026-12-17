package org.musichub.com.dao.demo;

import org.musichub.com.dao.UserDAO;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;

import java.util.ArrayList;
import java.util.List;

public class DemoUserDAO implements UserDAO {
    private static final List<Utente> utenti = new ArrayList<>();

    static {
        utenti.add(new Studente(1, "mario", "Mario", "Rossi", "1234", List.of(), List.of()));
        utenti.add(new Studente(2, "peppe", "Mario", "Rossi", "1234", List.of(), List.of()));
        utenti.add(new Studente(3, "carlo", "Mario", "Rossi", "1234", List.of(), List.of()));
        utenti.add(new Insegnante(4, "prof", "Luigi", "Verdi", "1234", List.of(), List.of()));
    }

    @Override
    public Utente login(String username, String password)  {
        for (Utente utente: utenti) {
            if (username.equals(utente.getUserName()) && password.equals(utente.getPasswordHash())) {
                return utente;
            }
        }
        return null;
    }
}
