package org.musichub.com.observer;

import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.NotificheDAO;

public class PrenotazioneSubjectFactory {

    private PrenotazioneSubjectFactory() {
    }

    public static PrenotazioneSubject creaPrenotazioneSubject() {
        NotificheDAO notificheDAO = FactoryDAO.getInstance().creaNotificheDAO();
        if (notificheDAO == null) {
            throw new IllegalStateException("Impossibile creare la NotificheDAO.");
        }

        PrenotazioneSubject subject = new PrenotazioneSubject();
        subject.attach(new NotificaObserver(subject, notificheDAO));
        return subject;
    }
}
