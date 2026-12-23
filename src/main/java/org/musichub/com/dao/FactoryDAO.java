package org.musichub.com.dao;

import org.musichub.com.dao.db.DBDaoFactory;
import org.musichub.com.dao.demo.DemoDAOFactory;
import org.musichub.com.dao.filesystem.FileSystemDAOFactory;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.utils.DBConnection;

public abstract class FactoryDAO {

    private static ModalitaPrersistenza modalitaConfigurata;

    protected FactoryDAO() {}

    public abstract LezioniDAO creaLezioniDAO();
    public abstract PrenotazioniDAO creaPrenotazioniDAO();
    public abstract NotificheDAO creaNotificheDAO();
    public abstract UserDAO creaUserDAO();

    private static final class Holder {
        private static final FactoryDAO INSTANCE = creaFactory();

        private Holder() {}

        private static FactoryDAO creaFactory() {
            return switch (modalitaConfigurata) {
                case DEMO -> new DemoDAOFactory();
                case FILESYSTEM -> new FileSystemDAOFactory();
                case DB -> new DBDaoFactory();
            };
        }
    }

    public static void configura(ModalitaPrersistenza modalita) throws DBNonRaggiungibile {
        if (modalita == null) {
            throw new IllegalArgumentException("Modalità di persistenza non valida.");
        }
        if (modalitaConfigurata != null) {
            throw new IllegalStateException("FactoryDAO già configurata con modalità: " + modalitaConfigurata);
        }
        modalitaConfigurata = modalita;

        if (modalita == ModalitaPrersistenza.DB) {
            DBConnection.getConnection();
        }
    }

    public static FactoryDAO getInstance() {
        if (modalitaConfigurata == null) {
            throw new IllegalStateException("FactoryDAO non configurata! Selezionare prima la persistenza.");
        }
        return Holder.INSTANCE;
    }
}
