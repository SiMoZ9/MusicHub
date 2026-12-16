package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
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
    private final List<Strumenti> strumenti;
    private final List<Generi> generi;

    // Costruttore protetto: solo le sottoclassi concrete possono invocarlo tramite super(...)
    protected Utente(Integer userID, String userName, String nome, String cognome,
                     String passwordHash, List<Strumenti> strumenti, List<Generi> generi) {
        this.userID = userID;
        this.userName = userName;
        this.nome = nome;
        this.cognome = cognome;
        this.passwordHash = passwordHash;
        this.strumenti = (strumenti != null) ? new ArrayList<>(strumenti) : new ArrayList<>();
        this.generi = (generi != null) ? new ArrayList<>(generi) : new ArrayList<>();
    }

    // Operazione astratta: elimina il campo ridondante "tipo" e abilita il polimorfismo
    public abstract TipoUtente getTipo();

    public Integer getUserID() { return userID; }

    // Utile al DAO quando salva un nuovo utente e gli assegna l'ID generato
    public void setUserID(Integer userID) {
        if (this.userID == null) {
            this.userID = userID;
        }
    }

    public String getUserName() { return userName; }
    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getPasswordHash() { return passwordHash; }

    public List<Strumenti> getStrumenti() {
        return Collections.unmodifiableList(strumenti);
    }

    public List<Generi> getGeneri() {
        return Collections.unmodifiableList(generi);
    }
}
