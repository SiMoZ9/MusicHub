package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;

public class RigaControllerGrafico {

    @FXML
    public Button prenotaLezione;

    @FXML
    private Label insegnante;

    @FXML
    private Label data;

    @FXML
    private Label strumento;

    @FXML
    private Label costo;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();
    private LezioneBean lezioneSelezionata;

    public void setDati(LezioneBean lezione) {
        this.lezioneSelezionata = lezione;

        if (lezione != null) {
            if (lezione.getNomeInsegnante() != null) {
                insegnante.setText(lezione.getNomeInsegnante());
            }
            if (lezione.getData() != null) {
                data.setText(lezione.getData().toString());
            }

            if (lezione.getStrumento() != null) {
                strumento.setText(lezione.getStrumento().toString());
            }

            if (lezione.getCosto() != null) {
                costo.setText(lezione.getCosto() + " €");
            }
        }
    }

    @FXML
    public void selezionaLezione() {
        try {
            if (lezioneSelezionata == null) {
                System.out.println("ciao");;
            }
            controller.selezionaLezione(lezioneSelezionata);
            FxmlLoader.setPage("/fxml/Prenotazione");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
