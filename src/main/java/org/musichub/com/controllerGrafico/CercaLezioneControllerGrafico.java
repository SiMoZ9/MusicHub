package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class CercaLezioneControllerGrafico {
    private static final ZoneId ZONA_ITALIA = ZoneId.of("Europe/Rome");
    private final PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    private DatePicker data;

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

        data.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.isBefore(LocalDate.now(ZONA_ITALIA))) {
                    setDisable(true);
                }
            }
        });
    }

    @FXML
    public void onTornaAllaHomeClick() {
        FxmlLoader.setPage("/fxml/HomePageStudent");
    }

    @FXML
    public void cercaLezioni() {
        vboxLezioniDisponibili.getChildren().clear();

        LocalDate dataScelta = data.getValue();
        Strumenti strumentoScelto = strumentoComboBox.getValue();
        Generi genereScelto = genereComboBox.getValue();

        if (dataScelta == null || strumentoScelto == null || genereScelto == null) {
            vboxLezioniDisponibili.getChildren().add(
                    new Label("Seleziona data, strumento e genere prima di cercare.")
            );
            return;
        }

        try {
            FiltriBean filtri = controllaFiltri(dataScelta, strumentoScelto, genereScelto);
            List<LezioneBean> lezioni = controller.getLezioni(filtri);

            if (lezioni.isEmpty()) {
                vboxLezioniDisponibili.getChildren().add(
                        new Label("Nessuna lezione disponibile per la data e i filtri selezionati.")
                );
                return;
            }
            for (LezioneBean lezione : lezioni) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/RigaLezione.fxml"));
                Parent riga = loader.load();

                RigaLezioniControllerGrafico rigaController = loader.getController();
                rigaController.setDati(lezione);

                vboxLezioniDisponibili.getChildren().add(riga);
            }
        } catch (IOException e) {
            e.printStackTrace();
            vboxLezioniDisponibili.getChildren().add(
                    new Label("Errore durante il caricamento dei risultati.")
            );
        }
    }

    private FiltriBean controllaFiltri(LocalDate data, Strumenti strumento, Generi genere) {
        return new FiltriBean(data, strumento, genere);
    }
}
