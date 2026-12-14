package dao;

import model.Notifica;

import java.time.LocalDate;
import java.util.List;

public interface NotificheDAO {
    void salvaNotifica(Notifica notifica);
    List<Notifica> caricaNotifiche(Integer userID);
}
