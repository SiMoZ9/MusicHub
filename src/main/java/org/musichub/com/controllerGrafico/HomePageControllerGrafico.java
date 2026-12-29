package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.NotificheBean;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.controller.LoginController;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.eccezioni.DAOException;

import java.util.List;

public class HomePageControllerGrafico {

    @FXML
    private Button logout;

    @FXML
    private Button prenotaLezione;

    @FXML
    private VBox prenotazioniAttive;

    @FXML
    private MenuButton notifiche;

    @FXML
    private ListView listaNotifiche;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    public void initialize() {
        caricaPrenotazioniAttive();
        if (notifiche != null) {
            notifiche.setOnShowing(event -> mostraNotifiche());
        }
        mostraNotifiche();
    }
    public void caricaPrenotazioniAttive() {
        prenotazioniAttive.getChildren().clear();

        try {
            List<PrenotazioneBean> prenotazioni = controller.getPrenotazioniAttive();

            if (prenotazioni == null || prenotazioni.isEmpty()) {
                prenotazioniAttive.getChildren().add(new Label("Nessuna prenotazione attiva al momento."));
                return;
            }

            for (PrenotazioneBean p : prenotazioni) {
                HBox riga = creaRigaPrenotazione(p);
                prenotazioniAttive.getChildren().add(riga);
            }
        } catch (DAOException _) {
            prenotazioniAttive.getChildren().add(new Label("Errore nel caricamento delle lezioni"));
        }
    }

    private HBox creaRigaPrenotazione(PrenotazioneBean p) {
        HBox riga = new HBox(15);
        riga.setAlignment(Pos.CENTER_LEFT);
        riga.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 6; -fx-background-color: #ffffff; -fx-background-radius: 6;");

        Label lblId = new Label(p.getLezioneID() != null ? "ID: " + p.getLezioneID() : "-");
        lblId.setPrefWidth(70);

        Label lblInsegnante = new Label(p.getInsegnante() != null ? p.getInsegnante() : "-");
        lblInsegnante.setPrefWidth(70);

        Label lblData = new Label(p.getData() != null ? p.getData().toString() : "-");
        lblData.setPrefWidth(70);

        Label lblOrario = new Label(p.getOra() != null ? p.getOra().toString() : "-");
        lblOrario.setPrefWidth(70);

        Label lblStato = new Label(p.getStatoPrenotazione() != null ? p.getStatoPrenotazione().toString() : "-");
        lblStato.setPrefWidth(70);

        Button btnAnnulla = new Button("Annulla");

        riga.getChildren().addAll(lblId, lblInsegnante, lblData, lblOrario, lblStato, btnAnnulla);
        return riga;
    }

    @FXML
    public void mostraNotifiche() {
        notifiche.getItems().clear();
        try {
            List<NotificheBean> lista = controller.getNotifiche();
            if (lista == null || lista.isEmpty()) {
                MenuItem vuota = new MenuItem("Nessuna notifica.");
                vuota.setDisable(true);
                notifiche.getItems().add(vuota);
                return;
            }
            for (NotificheBean n : lista) {
                if (n != null && n.getMessaggio() != null) {
                    notifiche.getItems().add(new MenuItem(n.getMessaggio()));
                }
            }
        } catch (DAOException _) {
            MenuItem errore = new MenuItem("Errore nel caricamento delle notifiche.");
            errore.setDisable(true);
            notifiche.getItems().add(errore);
        }
    }

    @FXML
    public void onPrenotaLezioneClick() {
        FxmlLoader.setPage("/fxml/CercaLezione");
    }

    @FXML
    public void onLogoutClick() {
        LoginController.logout();
        FxmlLoader.setPage("/fxml/Login");
    }
}
