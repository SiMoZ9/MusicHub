package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;

import java.time.LocalTime;

public class PrenotaControllerGrafico {
    @FXML
    private ComboBox<LocalTime> orari;

    @FXML
    private Button pagamento;

    private LezioneBean lezioneBean;
    private final PrenotaLezioniController controller = new PrenotaLezioniController();


    @FXML
    private void initialize() {
        orari.getItems().setAll(controller.getOrari());
    }

    public void setLezioneSelezionata(LezioneBean lezioneSelezionata) {
        this.lezioneBean = lezioneSelezionata;

        if (this.lezioneBean != null && this.lezioneBean.getOrariDisponibili() != null) {
            orari.getItems().setAll(this.lezioneBean.getOrariDisponibili());
        }
    }

    @FXML
    private void VaiAlPAgamento() {
        LocalTime orarioScelto = orari.getValue();
        if (orarioScelto == null) {
            return;
        }
    }
}
