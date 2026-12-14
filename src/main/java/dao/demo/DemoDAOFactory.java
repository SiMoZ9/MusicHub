package dao.demo;

import dao.FactoryDAO;
import dao.LezioniDAO;
import dao.NotificheDAO;
import dao.PrenotazioniDAO;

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
