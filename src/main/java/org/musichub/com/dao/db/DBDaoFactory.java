package org.musichub.com.dao.db;

import org.musichub.com.dao.*;

public class DBDaoFactory extends FactoryDAO {
    @Override
    public LezioniDAO creaLezioniDAO() {
        return new DBLezioniDAO();
    }

    @Override
    public PrenotazioniDAO creaPrenotazioniDAO() {
        return new DBPrenotazioniDAO();
    }

    @Override
    public NotificheDAO creaNotificheDAO() {
        return new DBNotificheDAO();
    }

    @Override
    public UserDAO creaUserDAO() {
        return new DBUserDAO();
    }
}
