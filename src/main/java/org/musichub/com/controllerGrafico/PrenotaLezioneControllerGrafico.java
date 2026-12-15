package org.musichub.com.controllerGrafico;

import de.jensd.fx.glyphs.fontawesome.utils.FontAwesomeIconFactory;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Lezione;

import java.util.List;

public class PrenotaLezioneControllerGrafico {
    public PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    public DatePicker data;

    @FXML
    private ComboBox<Strumenti> strumentoComboBox;

    @FXML
    private ComboBox<Generi> genereComboBox;

    @FXML
    public void initialize() {
        strumentoComboBox.getItems().setAll(Strumenti.values());
        genereComboBox.getItems().setAll(Generi.values());
    }

    @FXML
    public void onTornaAllaHomeClick() {
        FxmlLoader.setPage("/fxml/HomePageStudent");
    }


    public void cercaLezioni(FiltriBean filtri) {
        try {
            PrenotaLezioniController controller = new PrenotaLezioniController();
            List<LezioneBean> lezioni = controller.getLezioni();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
