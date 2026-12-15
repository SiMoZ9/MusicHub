package org.musichub.com.controllerGrafico;

import de.jensd.fx.glyphs.fontawesome.utils.FontAwesomeIconFactory;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Lezione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PrenotaLezioneControllerGrafico {
    public PrenotaLezioniController controller = new PrenotaLezioniController();
    private LezioneBean lezioneSelezionata;

    @FXML
    public DatePicker data;

    @FXML
    private ComboBox<Strumenti> strumentoComboBox;

    @FXML
    private ComboBox<Generi> genereComboBox;

    @FXML
    private VBox vboxLezioniDisponibili;

    @FXML
    private Button prenotaLezione;

    @FXML
    public void initialize() {
        strumentoComboBox.getItems().setAll(Strumenti.values());
        genereComboBox.getItems().setAll(Generi.values());
    }

    @FXML
    public void onTornaAllaHomeClick() {
        FxmlLoader.setPage("/fxml/HomePageStudent");
    }

    @FXML
    public void cercaLezioni() {
        // 1. Svuota la VBox dai risultati di eventuali ricerche precedenti
        vboxLezioniDisponibili.getChildren().clear();

        try {
            FiltriBean filtri = controllaFiltri(
                    data.getValue(),
                    strumentoComboBox.getValue(),
                    genereComboBox.getValue()
            );
            List<LezioneBean> lezioni = controller.getLezioni(filtri);

            if (!lezioni.isEmpty()) {
                for (LezioneBean lezione : lezioni) {

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/RigaLezione.fxml"));
                    Parent riga = loader.load();

                    RigaControllerGrafico rigaController = loader.getController();
                    rigaController.setDati(lezione);

                    // 2. QUESTA RIGA MANCAVA: aggiunge fisicamente la riga alla VBox!
                    vboxLezioniDisponibili.getChildren().add(riga);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private FiltriBean controllaFiltri(LocalDate data, Strumenti strumento, Generi genere) {

        return new FiltriBean(data, strumento, genere);
    }


}
