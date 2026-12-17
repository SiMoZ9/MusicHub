package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.eccezioni.SelezioneNonValida;

import java.time.LocalTime;

public class PrenotaControllerGrafico {

    @FXML
    private Label insegnante;

    @FXML
    private Label data;

    @FXML
    private Label strumento;

    @FXML
    private Label costo;

    @FXML
    private ComboBox<LocalTime> orari;

    @FXML
    private Button pagamento;


    private final PrenotaLezioniController controller = new PrenotaLezioniController();
    private LezioneBean lezioneBean;

    @FXML
    private void initialize() {
        this.lezioneBean = controller.getLezioneSelezionata();

        if (this.lezioneBean != null) {
            if (insegnante != null && lezioneBean.getNomeInsegnante() != null) {
                insegnante.setText(lezioneBean.getNomeInsegnante());
            }
            if (data != null && lezioneBean.getData() != null) {
                data.setText(lezioneBean.getData().toString());
            }

            if (strumento != null && lezioneBean.getStrumento() != null) {
                strumento.setText(lezioneBean.getStrumento().toString());
            }

            if (costo != null && lezioneBean.getCosto() != null) {
                costo.setText(lezioneBean.getCosto() + " €");
            }

            if (orari != null && lezioneBean.getOrariDisponibili() != null) {
                orari.getItems().setAll(lezioneBean.getOrariDisponibili());
                orari.setValue(null);
            }
        }

        if (pagamento != null && orari != null) {
            pagamento.setDisable(true);
            orari.setOnAction(event -> pagamento.setDisable(orari.getValue() == null));
        }
    }

    @FXML
    private void VaiAlPAgamento() {
        LocalTime orarioScelto = orari.getValue();
        if (lezioneBean == null || orarioScelto == null) {
            throw new SelezioneNonValida("Selezione non valida");
        }

        lezioneBean.setOrario(orarioScelto);
        controller.selezionaLezione(lezioneBean);

        FxmlLoader.setPage("/fxml/Pagamento");
    }


    @FXML
    private void tornaIndietroClick() {
        FxmlLoader.setPage("/fxml/CercaLezione");
    }

}
