package org.musichub.com.bean;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;

import java.time.LocalDate;

public class LezioneBean {
    private Insegnante insegnante;
    private Integer lezioneID;
    private LocalDate data;
    private Strumenti strumento;
    private Generi genere;

    public Insegnante getInsegnante() {
        return insegnante;
    }

    public void setInsegnante(Insegnante insegnante) {
        this.insegnante = insegnante;
    }

    public Integer getLezioneID() {
        return lezioneID;
    }

    public void setLezioneID(Integer lezioneID) {
        this.lezioneID = lezioneID;
    }
}
