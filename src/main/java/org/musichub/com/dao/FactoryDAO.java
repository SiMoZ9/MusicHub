package org.musichub.com.dao;

public abstract class FactoryDAO {
    public abstract LezioniDAO creaLezioniDAO();
    public abstract PrenotazioniDAO creaPrenotazioniDAO();
    public abstract NotificheDAO creaNotificheDAO();
}
