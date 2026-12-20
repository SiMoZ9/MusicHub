package org.musichub.com.utils;

import org.musichub.com.enumerator.TipoUtente;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;

public class GestoreSessione {

    private static GestoreSessione instance;

    private Utente utenteLoggato;

    private GestoreSessione() {}

    public static GestoreSessione getInstance() {
        if (instance == null) {
            instance = new GestoreSessione();
        }
        return instance;
    }

    public void login(Utente utente) {
        this.utenteLoggato = utente;
    }

    public void logout() {
        this.utenteLoggato = null;
    }

    public Utente getUtente() {
        return utenteLoggato;
    }

    public Studente getStudente() {
        if (utenteLoggato instanceof Studente s) {
            return s;
        }
        return null;
    }

    public Insegnante getInsegnante() {
        if (utenteLoggato instanceof Insegnante i) {
            return i;
        }
        return null;
    }

    public TipoUtente getTipo() {
        return utenteLoggato.getTipo();
    }

    public boolean isLoggedIn() {
        return utenteLoggato != null;
    }
}
