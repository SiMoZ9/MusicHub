package org.musichub.com.model;

import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Utente {
    protected Integer userID;
    private String userName;
    private String nome;
    private String cognome;
    private String passwordHash;
    private List<Strumenti> strumenti;

    protected Utente(Integer userID, String userName, String nome, String cognome, String passwordHash, List<Strumenti> strumenti) {
        this.userID = userID;
        this.userName = userName;
        this.nome = nome;
        this.cognome = cognome;
        this.passwordHash = passwordHash;
        this.strumenti = (strumenti != null) ? new ArrayList<>(strumenti) : new ArrayList<>();
    }

    protected Utente(Integer userID, String userName) {
        this(userID, userName, null, null, null, new ArrayList<>());
    }

    public abstract TipoUtente getTipo();

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        if (this.userID == null) {
            this.userID = userID;
        }
    }

    public String getUserName() {
        return userName;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public List<Strumenti> getStrumenti() {
        return Collections.unmodifiableList(strumenti);
    }


    public void setStrumenti(List<Strumenti> strumenti) {
        this.strumenti = strumenti;
    }


    public abstract boolean miaPrenotazione(Prenotazione p);

    public abstract boolean puoConfermare();
}
