package org.musichub.com.controllerGrafico;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import org.musichub.com.FxmlLoader;
import org.musichub.com.utils.GestoreSessione;

public class HomePageControllerGrafico {
    @FXML
    public Button logout;

    @FXML
    public Button prenotaLezione;

    @FXML
    public Button gestisciPrenotazioni;

    @FXML
    public Button home;

    @FXML
    public void onPrenotaLezioneClick() {
        FxmlLoader.setPage("/fxml/CercaLezione");
    }

    @FXML
    public void onLogoutClick() {
        FxmlLoader.setPage("/fxml/Login");
        GestoreSessione.getInstance().logout();
    }
}
