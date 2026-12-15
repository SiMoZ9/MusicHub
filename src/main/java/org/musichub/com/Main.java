package org.musichub.com;

import javafx.application.Application;

import javafx.stage.Stage;
import org.musichub.com.controller.LoginController;
import org.musichub.com.controllerGrafico.HomePageControllerGrafico;
import org.musichub.com.enumerator.ModalitaGUI;
import org.musichub.com.utils.ModalitaUI;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FxmlLoader fxmlLoader = new FxmlLoader();
        fxmlLoader.start(stage);
    }

    public static void main(String[] args) {
        launch();
        if (ModalitaUI.getModalita() == ModalitaGUI.Colori) {
            FxmlLoader.setPage("/fxml/HomepageStudent");
        }
    }
}