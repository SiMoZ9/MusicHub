package org.musichub.com.dao.filesystem;

import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.dao.PrenotazioniDAO;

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
