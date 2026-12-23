package org.musichub.com.dao.db;

import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.model.Notifica;

import java.util.List;

public class DBNotificheDAO implements NotificheDAO {

    @Override
    public void salvaNotifica(Notifica notifica) {
        return;
    }

    @Override
    public List<Notifica> caricaNotifiche(Integer userID) {
        return List.of();
    }
}
