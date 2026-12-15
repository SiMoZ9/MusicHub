package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.musichub.com.bean.LezioneBean;

public class RigaControllerGrafico {

    @FXML
    private Label insegnante;

    @FXML
    private Label data;

    @FXML
    private Label strumento;

    @FXML
    private Label costo;

    private LezioneBean lezione;
    private PrenotaLezioneControllerGrafico controllerPadre;

    public void setDati(LezioneBean lezione) {
        this.lezione = lezione;

        insegnante.setText(lezione.getNomeInsegnante());
        data.setText(lezione.getData().toString());
        costo.setText(lezione.getCosto() + " €");
    }
}
