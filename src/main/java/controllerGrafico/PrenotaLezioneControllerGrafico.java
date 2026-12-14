package controllerGrafico;

import bean.FiltriBean;
import controller.PrenotaLezioniController;

public class PrenotaLezioneControllerGrafico {
    public PrenotaLezioniController controller = new PrenotaLezioniController();

    public PrenotaLezioneControllerGrafico() {}

    public void cercaLezioni(FiltriBean filtri) {
        controller.getLezioni();
    }

}
