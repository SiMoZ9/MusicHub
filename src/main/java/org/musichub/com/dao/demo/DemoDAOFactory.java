package org.musichub.com.dao.demo;

import org.musichub.com.dao.*;

public class DemoDAOFactory extends FactoryDAO  {

    @Override
    public LezioniDAO creaLezioniDAO() {
        return new DemoLezioniDAO();
    }

    @Override
    public PrenotazioniDAO creaPrenotazioniDAO() {
        return new DemoPrenotazioniDAO();
    }

    @Override
    public NotificheDAO creaNotificheDAO() {
        return new DemoNotificheDAO();
    }

    @Override
    public UserDAO creaUserDAO() { return new DemoUserDAO(); }
}
