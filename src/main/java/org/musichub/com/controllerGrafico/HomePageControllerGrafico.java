package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.controller.LoginController;
import org.musichub.com.controller.PrenotaLezioniController;

import java.io.IOException;
import java.util.List;

public class HomePageControllerGrafico {

    @FXML
    private Button logout;

    @FXML
    private Button prenotaLezione;

    @FXML
    private VBox prenotazioniAttive;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    public void initialize() {
        System.out.println("Cornelio");
        caricaPrenotazioniAttive();
    }


    public void caricaPrenotazioniAttive()  {
        prenotazioniAttive.getChildren().clear();

        List<PrenotazioneBean> prenotazioni = controller.getPrenotazioniAttive();

        System.out.println("prenotazioni");

        if (prenotazioni == null || prenotazioni.isEmpty()) {
            prenotazioniAttive.getChildren().add(new Label("Nessuna prenotazione attiva al momento."));
            return;
        }

        for (PrenotazioneBean p : prenotazioni) {
            try {
                System.out.println(p);
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/RigaPrenotazioni.fxml"));
                Parent riga = loader.load();

                RigaPrenotazioniStudenteControllerGrafico rigaController = loader.getController();
                if (rigaController != null) {
                    rigaController.setDati(p);
                }

                prenotazioniAttive.getChildren().add(riga);
            } catch (IOException e) {
                prenotazioniAttive.getChildren().add(new Label("Errore nel caricamento di una prenotazione."));
                e.printStackTrace();
            }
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
