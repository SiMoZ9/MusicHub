package org.musichub.com.controllerGrafico;


import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.musichub.com.FxmlLoader;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.ModalitaGUI;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.utils.ModalitaUI;


public class StartPageControllerGrafico {

    @FXML
    private RadioButton DEMO;

    @FXML
    private RadioButton FILESYSTEM;

    @FXML
    private RadioButton DBMS;

    @FXML
    private RadioButton Colori;

    @FXML
    private RadioButton BiancoNero;

    private final ToggleGroup modalitaPersistenza = new ToggleGroup();
    private final ToggleGroup modalitaGUI = new ToggleGroup();

    @FXML
    public void initialize() {
        DEMO.setToggleGroup(modalitaPersistenza);
        DEMO.setUserData(ModalitaPrersistenza.DEMO);

        FILESYSTEM.setToggleGroup(modalitaPersistenza);
        FILESYSTEM.setUserData(ModalitaPrersistenza.FILESYSTEM);

        DBMS.setToggleGroup(modalitaPersistenza);
        DBMS.setUserData(ModalitaPrersistenza.DB);


        Colori.setToggleGroup(modalitaGUI);
        Colori.setUserData(ModalitaGUI.COLORI);

        BiancoNero.setToggleGroup(modalitaGUI);
        BiancoNero.setUserData(ModalitaGUI.BIANCONERO);


    }

    @FXML
    private void onConfermaClick() throws DBNonRaggiungibile {
        if ( modalitaPersistenza.getSelectedToggle() == null || modalitaGUI.getSelectedToggle() == null) {
            return;
        }

        ModalitaPrersistenza persistenzaScelta = (ModalitaPrersistenza) modalitaPersistenza.getSelectedToggle().getUserData();
        ModalitaGUI guiScelta = (ModalitaGUI) modalitaGUI.getSelectedToggle().getUserData();

        FactoryDAO.configura(persistenzaScelta);
        System.out.println(FactoryDAO.getInstance());

        if (guiScelta == ModalitaGUI.BIANCONERO) {
            ModalitaUI.setModalita(ModalitaGUI.BIANCONERO);
        } else {
            ModalitaUI.setModalita(ModalitaGUI.COLORI);
        }

        FxmlLoader.setPage("/fxml/Login");
    }
}