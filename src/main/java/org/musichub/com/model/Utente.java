package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.util.List;

public abstract class Utente {
    private String userName;
    private String nome;
    private String cognome;
    private String passwordHash;
    protected Integer userID;
    private List<Strumenti> strumenti;
    private List<Generi> generi;

    public Utente(String userName, String nome, String cognome, List<Strumenti> strumenti, List<Generi> generi) {
        this.userName = userName;
        this.nome = nome;
        this.cognome = cognome;
        this.strumenti = strumenti;
        this.generi = generi;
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

    public String getPasswordHash() {
        return passwordHash;
    }

    public List<Strumenti> getStrumenti() {
        return strumenti;
    }

    public List<Generi> getGeneri() {
        return generi;
    }

    public Integer getUserID() {
        return userID;
    }

}
