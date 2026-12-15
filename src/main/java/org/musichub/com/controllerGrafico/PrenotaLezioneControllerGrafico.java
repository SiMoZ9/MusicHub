package org.musichub.com.controllerGrafico;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.controller.PrenotaLezioniController;

public class PrenotaLezioneControllerGrafico {
    public PrenotaLezioniController controller = new PrenotaLezioniController();

    public PrenotaLezioneControllerGrafico() {}

    public void cercaLezioni(FiltriBean filtri) {
        controller.getLezioni();
    }

}
