package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.musichub.com.bean.PrenotazioneBean;


public class RigaPrenotazioniStudenteControllerGrafico {

    @FXML
    private Label lezioneID;

    @FXML
    private Label insegnante;

    @FXML
    private Label data;

    @FXML
    private Label orario;

    @FXML
    private Label statoPrenotazione;

    @FXML
    private Button annulla;

    public void setDati(PrenotazioneBean prenotazioneBean) {
        if (prenotazioneBean != null) {
            lezioneID.setText(prenotazioneBean.getLezioneID().toString());
            insegnante.setText(prenotazioneBean.getInsegnante());
            data.setText(prenotazioneBean.getData().toString());
            orario.setText(prenotazioneBean.getOra().toString());
            statoPrenotazione.setText(prenotazioneBean.getStatoPrenotazione().toString());
        }
    }

}
