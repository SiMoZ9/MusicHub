package org.musichub.com.dao.filesystem;

import org.musichub.com.dao.*;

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

    @Override
    public UserDAO creaUserDAO() {
        return null;
    }
}
