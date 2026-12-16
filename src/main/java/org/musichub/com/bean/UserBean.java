package org.musichub.com.bean;

import org.musichub.com.enumerator.TipoUtente;

public class UserBean {
    private String username;
    private Integer userID;
    private TipoUtente tipo;

    public UserBean(String username, Integer userID, TipoUtente tipo) {
        this.username = username;
        this.userID = userID;
        this.tipo = tipo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public TipoUtente getTipo() {
        return tipo;
    }

    public void setTipo(TipoUtente tipo) {
        this.tipo = tipo;
    }
}
