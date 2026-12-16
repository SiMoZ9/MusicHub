package org.musichub.com.dao;

import org.musichub.com.dao.db.DBDaoFactory;
import org.musichub.com.dao.demo.DemoDAOFactory;
import org.musichub.com.dao.filesystem.FileSystemDAOFactory;
import org.musichub.com.enumerator.ModalitaPrersistenza;

public abstract class FactoryDAO {

    private static FactoryDAO instance;

    protected FactoryDAO() {}

    public abstract LezioniDAO creaLezioniDAO();
    public abstract PrenotazioniDAO creaPrenotazioniDAO();
    public abstract NotificheDAO creaNotificheDAO();
    public abstract UserDAO creaUserDAO();

    public static synchronized void configura(ModalitaPrersistenza modalita) {
        if (modalita == null) {
            throw new IllegalArgumentException("Modalità di persistenza non valida.");
        }
        switch (modalita) {
            case DEMO -> instance = new DemoDAOFactory();
            case FILESYSTEM -> instance = new FileSystemDAOFactory();
            case DB -> instance = new DBDaoFactory();
        }
    }

    // 4. Punto di accesso globale usato da tutti i Controller Applicativi[span_22](start_span)[span_22](end_span)
    public static synchronized FactoryDAO getInstance() {
        if (instance == null) {
            throw new IllegalStateException("FactoryDAO non configurata! Selezionare prima la persistenza.");
        }
        return instance;
    }
}
