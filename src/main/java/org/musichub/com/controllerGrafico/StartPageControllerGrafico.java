package org.musichub.com.controllerGrafico;


import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.musichub.com.FxmlLoader;
import org.musichub.com.controller.StartPageController;
import org.musichub.com.enumerator.ModalitaGUI;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.utils.ModalitaUI;


public class StartPageControllerGrafico {


    @FXML
    private RadioButton demo;

    @FXML
    private RadioButton filesystem;

    @FXML
    private RadioButton dbms;

    @FXML
    private RadioButton colori;

    @FXML
    private RadioButton biancoNero;

    private final ToggleGroup modalitaPersistenza = new ToggleGroup();
    private final ToggleGroup modalitaGUI = new ToggleGroup();
    private final StartPageController controller = new StartPageController();

    @FXML
    public void initialize() {
        demo.setToggleGroup(modalitaPersistenza);
        demo.setUserData(ModalitaPrersistenza.DEMO);

        filesystem.setToggleGroup(modalitaPersistenza);
        filesystem.setUserData(ModalitaPrersistenza.FILESYSTEM);

        dbms.setToggleGroup(modalitaPersistenza);
        dbms.setUserData(ModalitaPrersistenza.DB);


        colori.setToggleGroup(modalitaGUI);
        colori.setUserData(ModalitaGUI.COLORI);

        biancoNero.setToggleGroup(modalitaGUI);
        biancoNero.setUserData(ModalitaGUI.BIANCONERO);


    }
    
    @FXML
    private void onConfermaClick() {
        if ( modalitaPersistenza.getSelectedToggle() == null || modalitaGUI.getSelectedToggle() == null) {
            return;
        }

        ModalitaPrersistenza persistenzaScelta = (ModalitaPrersistenza) modalitaPersistenza.getSelectedToggle().getUserData();
        ModalitaGUI guiScelta = (ModalitaGUI) modalitaGUI.getSelectedToggle().getUserData();

        controller.configuraPersistenza(persistenzaScelta);

        if (guiScelta == ModalitaGUI.BIANCONERO) {
            ModalitaUI.setModalita(ModalitaGUI.BIANCONERO);
        } else {
            ModalitaUI.setModalita(ModalitaGUI.COLORI);
        }

        FxmlLoader.setPage("/fxml/Login");
    }
}