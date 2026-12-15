package org.musichub.com.controllerGrafico;


import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.musichub.com.FxmlLoader;
import org.musichub.com.dao.CreatorDAO;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.enumerator.ModalitaGUI;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.utils.FactoryConfig;
import org.musichub.com.utils.ModalitaUI;


public class StartPageControllerGrafico {
    @FXML
    private Button inizia;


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
        Colori.setUserData(ModalitaGUI.Colori);

        BiancoNero.setToggleGroup(modalitaGUI);
        BiancoNero.setUserData(ModalitaGUI.BiancoNero);


    }

    @FXML
    private void onConfermaClick(){
        if ( modalitaPersistenza.getSelectedToggle() == null || modalitaGUI.getSelectedToggle() == null) {
            return;
        }

        ModalitaPrersistenza persistenzaScelta = (ModalitaPrersistenza) modalitaPersistenza.getSelectedToggle().getUserData();
        ModalitaGUI guiScelta = (ModalitaGUI) modalitaGUI.getSelectedToggle().getUserData();

        FactoryConfig.impostaFactory(CreatorDAO.creaFactory(persistenzaScelta));

        System.out.println(FactoryConfig.getDaoFactory());
        if (guiScelta == ModalitaGUI.BiancoNero) {
            ModalitaUI.setModalita(ModalitaGUI.BiancoNero);
        } else {
            ModalitaUI.setModalita(ModalitaGUI.Colori);
        }

        FxmlLoader.setPage("/fxml/HomepageStudent");
    }
}