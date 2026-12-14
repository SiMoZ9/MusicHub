package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Lezione {
    private Integer lezioneID;
    private LocalTime durata;
    private LocalDate giorno;
    private List<LocalTime> orariDisponibili;
    private Double costo;

    public Integer getLezioneID() {
        return lezioneID;
    }

    public LocalTime getDurata() {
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
}