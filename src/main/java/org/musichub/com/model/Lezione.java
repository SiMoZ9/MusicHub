package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Lezione {
    private Integer lezioneID;
    private LocalDate data;
    private Integer durata;
    private LocalDate giorno;
    private List<LocalTime> orariDisponibili;
    private Double costo;
    private Insegnante insegnante;
    private Strumenti strumento;
    private Generi genere;

    public Integer getLezioneID() {
        return lezioneID;
    }

    public LocalDate getData() {
        return data;
    }

    public Integer getDurata() {
        return durata;
    }

    public LocalDate getGiorno() {
        return giorno;
    }

    public List<LocalTime> getOrariDisponibili() {
        return orariDisponibili;
    }

    public Double getCosto() {
        return costo;
    }

    public Insegnante getInsegnante() { return insegnante; }

    public Strumenti getStrumento() {
        return strumento;
    }

    public Generi getGeneri() {
        return genere;
    }

}