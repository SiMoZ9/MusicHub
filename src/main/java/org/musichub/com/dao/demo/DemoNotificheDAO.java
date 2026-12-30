package org.musichub.com.dao.demo;

import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.model.Notifica;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DemoNotificheDAO implements NotificheDAO {

    private static final List<Notifica> archivioNotifiche = new ArrayList<>();
    private static int counterID = 1;

    @SuppressWarnings("java:S2696")

    @Override
    public void salvaNotifica(Notifica notifica) {
        if (notifica == null) {
            return;
        }
        if (notifica.getNotificaID() == null) {
            notifica.setNotificaID(counterID++);
            archivioNotifiche.add(notifica);
        }
    }

    @Override
    public List<Notifica> caricaNotifiche(Integer userID) {
        List<Notifica> risultato = new ArrayList<>();
        if (userID == null) {
            return risultato;
        }

        for (Notifica n : archivioNotifiche) {
            if (n != null
                    && n.getDestinatario() != null
                    && Objects.equals(userID, n.getDestinatario().getUserID())) {
                risultato.add(n);
            }
        }
        return risultato;
    }
}
