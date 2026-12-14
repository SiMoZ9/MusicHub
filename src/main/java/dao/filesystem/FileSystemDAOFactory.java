package dao.filesystem;

import dao.FactoryDAO;
import dao.LezioniDAO;
import dao.NotificheDAO;
import dao.PrenotazioniDAO;

public class FileSystemDAOFactory extends FactoryDAO {
    @Override
    public LezioniDAO creaLezioniDAO() {
        return null;
    }

    @Override
    public PrenotazioniDAO creaPrenotazioniDAO() {
        return null;
    }

    @Override
    public NotificheDAO creaNotificheDAO() {
        return null;
    }
}
