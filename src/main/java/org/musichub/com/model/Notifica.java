package org.musichub.com.model;

import java.time.LocalDate;

public class Notifica {
    private Integer notificaID;
    private final Utente destinatario;
    private String messaggio;
    private LocalDate data;

    public Notifica(Utente destinatario, String messaggio, LocalDate data) {
        this.destinatario = destinatario;
        this.messaggio = messaggio;
        this.data = data;
    }

    public Integer getNotificaID() {
        return notificaID;
    }

    public Utente getDestinatario() {
        return destinatario;
    }

    public String getMessaggio() {
        return messaggio;
    }

    public LocalDate getData() {
        return data;
    }

    public void setNotificaID(Integer id) {
        this.notificaID = id;
    }

    public void setMessaggio(String messaggio) {
        this.messaggio = messaggio;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

}
