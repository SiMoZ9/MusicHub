package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.NotificheBean;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.controller.LoginController;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.eccezioni.DAOException;
import org.musichub.com.utils.CreatoreListaPrenotazioni;

import java.util.List;

public class HomePageInsegnanteControllerGrafico {

    @FXML
    private VBox prenotazioniAttive;

    @FXML
    private MenuButton notifiche;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    public void initialize() {
        if (prenotazioniAttive.getChildren().isEmpty())
            caricaPrenotazioniAttive();
        if (notifiche != null) {
            notifiche.setOnShowing(event -> mostraNotifiche());
        }
        mostraNotifiche();
    }

    private void caricaPrenotazioniAttive() {
        prenotazioniAttive.getChildren().clear();

        try {
            List<PrenotazioneBean> prenotazioni = controller.getPrenotazioniAttive();

            if (prenotazioni == null || prenotazioni.isEmpty()) {
                prenotazioniAttive.getChildren().add(new Label("Nessuna prenotazione attiva al momento."));
                return;
            }

            for (PrenotazioneBean p : prenotazioni) {
                HBox riga = CreatoreListaPrenotazioni.creaRigaPrenotazioneInsegnante(p, event -> confermaClick(p));
                prenotazioniAttive.getChildren().add(riga);
            }
        } catch (DAOException _) {
            prenotazioniAttive.getChildren().add(new Label("Errore nel caricamento delle lezioni"));
        }
    }


    private void confermaClick(PrenotazioneBean p) {
        controller.confermaPrenotazione(p);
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
    public void onLogoutClick() {
        LoginController.logout();
        FxmlLoader.setPage("/fxml/Login");
    }
}
