package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.LezioneBean;

public class RigaLezioniControllerGrafico {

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
        if (lezioneSelezionata == null) {
            throw new IllegalStateException("Nessuna lezione selezionata");
        }

        FXMLLoader loader = FxmlLoader.setPage("/fxml/Prenotazione");
        PrenotaControllerGrafico prenotaController = loader.getController();
        prenotaController.setLezione(lezioneSelezionata);
    }
}
