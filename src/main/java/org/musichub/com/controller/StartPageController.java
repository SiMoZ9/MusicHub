package org.musichub.com.controller;

import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.eccezioni.ConfigurazionePersistenzaException;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.utils.DBConnection;

import java.io.IOException;
import java.sql.SQLException;

public class StartPageController {
    public void configuraPersistenza(ModalitaPrersistenza modalita) throws ConfigurazionePersistenzaException {
        if (modalita == null) {
            throw new IllegalArgumentException("Selezionare una modalità di persistenza.");
        }

        try {
            if (modalita == ModalitaPrersistenza.DB)
                DBConnection.init();
            FactoryDAO.configura(modalita);
        }  catch (SQLException | DBNonRaggiungibile | IOException e) {
            throw new ConfigurazionePersistenzaException("Errore", e);
        }
    }
}
