package org.musichub.com.dao.demo;

import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.dao.PrenotazioniDAO;

public class DemoDAOFactory extends FactoryDAO  {
    private final LezioniDAO lezioniDAO = new DemoLezioniDAO();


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
        return null;
    }
}
