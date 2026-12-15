package org.musichub.com.bean;

import org.musichub.com.model.Insegnante;

public class LezioneBean {
    private Insegnante insegnante;
    private Integer lezioneID;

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
