package org.musichub.com.dao;

import org.musichub.com.model.Notifica;

import java.util.List;

public interface NotificheDAO {
    void salvaNotifica(Notifica notifica);
    List<Notifica> caricaNotifiche(Integer userID);
}
