package org.musichub.com.controller;

import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.eccezioni.ConfigurazionePersistenzaException;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.ModalitaPrersistenza;

public class StartPageController {
    public void configuraPersistenza(ModalitaPrersistenza modalita) throws ConfigurazionePersistenzaException {
        if (modalita == null) {
            throw new IllegalArgumentException("Selezionare una modalità di persistenza.");
        }

        try {
            FactoryDAO.configura(modalita);
        } catch (DBNonRaggiungibile _) {
            throw new ConfigurazionePersistenzaException("Impossibile inizializzare la modalità " + modalita + ": database non raggiungibile.");
        }
    }
}
