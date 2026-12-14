package dao;

import model.Notifica;

import java.util.List;

public interface NotificheDAO {
    List<Notifica> caricaNotifiche(Integer userID);
}
