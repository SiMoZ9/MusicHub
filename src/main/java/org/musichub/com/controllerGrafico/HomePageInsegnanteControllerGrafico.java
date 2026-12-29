package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.controller.LoginController;
import org.musichub.com.controller.PrenotaLezioniController;
import org.musichub.com.eccezioni.DAOException;
import org.musichub.com.utils.ListePrenotazioniPopolatore;

public class HomePageInsegnanteControllerGrafico {

    @FXML
    private VBox prenotazioniAttive;

    @FXML
    private MenuButton notifiche;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();

    @FXML
    public void initialize() {
        caricaPrenotazioniAttive();
        if (notifiche != null) {
            notifiche.setOnShowing(event -> mostraNotifiche());
            mostraNotifiche();
        }
    }

    public void caricaPrenotazioniAttive() {
        try {
            ListePrenotazioniPopolatore.mostraPrenotazioni(
                    prenotazioniAttive,
                    controller.getPrenotazioniAttive(),
                    PrenotazioneBean::getStudente,
                    this::creaMenuAzioni
            );
        } catch (DAOException _) {
            ListePrenotazioniPopolatore.mostraMessaggioPrenotazioni(
                    prenotazioniAttive,
                    "Errore nel caricamento delle lezioni"
            );
        }
    }

    private Node creaMenuAzioni(PrenotazioneBean p) {
        MenuButton btnAzioni = new MenuButton("Azioni");
        MenuItem conferma = new MenuItem("Conferma");
        MenuItem annulla = new MenuItem("Annulla");

        conferma.setOnAction(event -> controller.confermaPrenotazione(p));
        btnAzioni.getItems().addAll(conferma, annulla);
        return btnAzioni;
    }

    @FXML
    public void mostraNotifiche() {
        try {
            ListePrenotazioniPopolatore.mostraNotifiche(notifiche, controller.getNotifiche());
        } catch (DAOException _) {
            ListePrenotazioniPopolatore.mostraNotificaDisabilitata(
                    notifiche,
                    "Errore nel caricamento delle notifiche."
            );
        }
    }

    @FXML
    public void onLogoutClick() {
        LoginController.logout();
        FxmlLoader.setPage("/fxml/Login");
    }
}
