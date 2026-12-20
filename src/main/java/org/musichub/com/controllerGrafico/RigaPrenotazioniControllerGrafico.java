package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.musichub.com.bean.PrenotazioneBean;

public class RigaPrenotazioniControllerGrafico {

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

    private PrenotazioneBean prenotazioneBean;

    public void setDati(PrenotazioneBean prenotazioneBean) {
        this.prenotazioneBean = prenotazioneBean;

        if (prenotazioneBean == null) {
            return;
        }

        if (lezioneID != null && prenotazioneBean.getLezioneID() != null) {
            lezioneID.setText(prenotazioneBean.getLezioneID().toString());
        }
        if (insegnante != null && prenotazioneBean.getNomeInsegnante() != null) {
            insegnante.setText(prenotazioneBean.getNomeInsegnante());
        }
        if (data != null && prenotazioneBean.getData() != null) {
            data.setText(prenotazioneBean.getData().toString());
        }
        if (orario != null && prenotazioneBean.getOrario() != null) {
            orario.setText(prenotazioneBean.getOrario().toString());
        }
        if (statoPrenotazione != null && prenotazioneBean.getStatoPrenotazione() != null) {
            statoPrenotazione.setText(prenotazioneBean.getStatoPrenotazione().toString());
        }
    }

    @FXML
    public void annullaLezione() {
        // Non implementato
    }
}
