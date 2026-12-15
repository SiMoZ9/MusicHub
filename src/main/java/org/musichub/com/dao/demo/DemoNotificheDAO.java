package org.musichub.com.dao.demo;

import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.model.Notifica;

import java.util.ArrayList;
import java.util.List;

public class DemoNotificheDAO implements NotificheDAO {

    private static final List<Notifica> risultati = new ArrayList<>();
    private static int counterID = 1;

    @Override
    public void salvaNotifica(Notifica notifica) {
        if (notifica.getNotificaID() == null) {
            notifica.setNotificaID(counterID);
            risultati.add(notifica);
        }
    }

    @Override
    public List<Notifica> caricaNotifiche(Integer userID) {
        for (Notifica n: risultati) {
            if (n != null && n.getDestinatario() != null && userID.equals(n.getDestinatario().getUserID())) {
                risultati.add(n);
            }
        }
        return risultati;
    }
}
