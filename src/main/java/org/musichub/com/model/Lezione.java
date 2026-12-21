package org.musichub.com.model;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Lezione {
    private Integer lezioneID;
    private LocalDate data;
    private final Integer durata;
    private final List<LocalTime> orariDisponibili;
    private final Double costo;
    private Insegnante insegnante;
    private Strumenti strumento;
    private final Generi genere;

    public Lezione(Integer lezioneID, LocalDate data, Integer durata, List<LocalTime> orariDisponibili, Double costo, Insegnante insegnante, Strumenti strumento, Generi genere) {
        this.lezioneID = lezioneID;
        this.data = data;
        this.durata = durata;
        this.orariDisponibili = orariDisponibili;
        this.costo = costo;
        this.insegnante = insegnante;
        this.strumento = strumento;
        this.genere = genere;
    }

    public Integer getLezioneID() {
        return lezioneID;
    }

    public LocalDate getData() {
        return data;
    }

    public Integer getDurata() {
        return durata;
    }

    public List<LocalTime> getOrariDisponibili() {
        return orariDisponibili;
    }

    public Double getCosto() {
        return costo;
    }

    public String getNomeInsegnante() {
        return insegnante.getNome();
    }

    public Insegnante getInsegnante() {
        return insegnante;
    }

    public Strumenti getStrumento() {
        return strumento;
    }

    public Generi getGenere() {
        return genere;
    }

    public void setLezioneID(Integer lezioneID) {
        this.lezioneID = lezioneID;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setInsegnante(Insegnante insegnante) {
        this.insegnante = insegnante;
    }

    public void setStrumento(Strumenti strumento) {
        this.strumento = strumento;
    }


    public boolean haOrariDisponibili() {
        return orariDisponibili != null && !orariDisponibili.isEmpty();
    }

    public boolean isOrarioDisponibile(LocalTime orario) {
        return orario != null && this.orariDisponibili.contains(orario);
    }

    public List<LocalTime> getOrariPrenotabili(LocalDateTime adesso) {
        List<LocalTime> orariValidi = new ArrayList<>();

        if (this.data == null || this.orariDisponibili == null || adesso == null) {
            return orariValidi;
        }
        if (this.data.isBefore(adesso.toLocalDate())) {
            return orariValidi;
        }
        if (this.data.isAfter(adesso.toLocalDate())) {
            return new ArrayList<>(this.orariDisponibili);
        }
        for (LocalTime orario : this.orariDisponibili) {
            if (orario != null && LocalDateTime.of(this.data, orario).isAfter(adesso)) {
                orariValidi.add(orario);
            }
        }
        return orariValidi;
    }

    public boolean isOrarioPrenotabile(LocalTime orario, LocalDateTime adesso) {
        if (!isOrarioDisponibile(orario) || this.data == null || adesso == null) {
            return false;
        }
        return LocalDateTime.of(this.data, orario).isAfter(adesso);
    }

    /**
     * Metodo di dominio controllato: rimuove lo slot prenotato.
     */
    public void prenotaOrario(LocalTime orario) {
        if (!isOrarioDisponibile(orario)) {
            throw new IllegalStateException("L'orario selezionato non è più disponibile.");
        }
        this.orariDisponibili.remove(orario);
    }

}