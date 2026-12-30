package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.eccezioni.DatiNonValidiException;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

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
    private Slider prezzo;

    @FXML
    private Label prezzoLabel;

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

        prezzo.valueProperty().addListener((obs, vecchio, nuovo) ->
                prezzoLabel.setText(String.valueOf(nuovo.intValue())));
    }

    @FXML
    public void onTornaAllaHomeClick() {
        FxmlLoader.setPage("/fxml/HomepageStudent");
    }

    @FXML
    public void cercaLezioni()  {
        vboxLezioniDisponibili.getChildren().clear();

        LocalDate dataScelta = data.getValue();
        Strumenti strumentoScelto = strumentoComboBox.getValue();
        Generi genereScelto = genereComboBox.getValue();
        double prezzoScelto = prezzo.getValue();

        if (dataScelta == null || strumentoScelto == null || genereScelto == null || prezzoScelto == 0) {
            vboxLezioniDisponibili.getChildren().add(
                    new Label("Seleziona data, strumento e genere prima di cercare.")
            );
            return;
        }

        try {
            FiltriBean filtri = new FiltriBean(dataScelta, strumentoScelto, genereScelto, prezzoScelto);
            List<LezioneBean> lezioni = controller.getLezioni(filtri);

            if (lezioni == null || lezioni.isEmpty()) {
                vboxLezioniDisponibili.getChildren().add(
                        new Label("Nessuna lezione disponibile per la data e i filtri selezionati.")
                );
                return;
            }

            for (LezioneBean lezione : lezioni) {
                HBox riga = creaRigaLezione(lezione);
                vboxLezioniDisponibili.getChildren().add(riga);
            }
        } catch (DatiNonValidiException e) {
            vboxLezioniDisponibili.getChildren().add(
                    new Label(e.getMessage())
            );
        }
    }

    // Metodo privato per creare le righe in base a quante lezioni trova

    private HBox creaRigaLezione(LezioneBean lezione) {
        HBox riga = new HBox(15);
        riga.setAlignment(Pos.CENTER_LEFT);
        riga.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 6; -fx-background-color: #ffffff; -fx-background-radius: 6;");

        Label lblInsegnante = new Label(lezione.getNomeInsegnante());
        lblInsegnante.setPrefWidth(150);

        Label lblData = new Label(lezione.getData().toString());
        lblData.setPrefWidth(100);

        Label lblStrumento = new Label(lezione.getStrumento().toString());
        lblStrumento.setPrefWidth(110);

        Label lblCosto = new Label(lezione.getCosto().toString());
        lblCosto.setPrefWidth(70);

        Button btnPrenota = new Button("Prenota");
        btnPrenota.setOnAction(event -> selezionaLezione(lezione));

        riga.getChildren().addAll(lblInsegnante, lblData, lblStrumento, lblCosto, btnPrenota);
        return riga;
    }

    private void selezionaLezione(LezioneBean lezioneSelezionata) {
        if (lezioneSelezionata == null) {
            throw new IllegalStateException("Nessuna lezione selezionata");
        }

        FXMLLoader loader = FxmlLoader.setPage("/fxml/Prenotazione");
        PrenotaControllerGrafico prenotaController = loader.getController();
        if (prenotaController != null) {
            prenotaController.setLezione(lezioneSelezionata);
        }
    }
}
