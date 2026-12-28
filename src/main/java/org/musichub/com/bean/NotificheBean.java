package org.musichub.com.bean;

public class NotificheBean {
    private int notificheID;
    private String destinatario;
    private String messaggio;

    public int getNotificheID() {
        return notificheID;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMessaggio() {
        return messaggio;
    }

    public void setNotificheID(int notificheID) {
        this.notificheID = notificheID;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setMessaggio(String messaggio) {
        this.messaggio = messaggio;
    }
}