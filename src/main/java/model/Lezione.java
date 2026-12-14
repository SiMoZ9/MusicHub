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

    public Lezione()
}